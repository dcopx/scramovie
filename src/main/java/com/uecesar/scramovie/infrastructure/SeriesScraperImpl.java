package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.*;
import com.uecesar.scramovie.dto.SeriesScrapingResult;
import com.uecesar.scramovie.repository.GenreRepository;
import lombok.RequiredArgsConstructor;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SeriesScraperImpl extends JsoupExtractor implements SeriesScraper {

    private final BrowserService browserService;
    private final GenreRepository genreRepository;

    @Override
    public boolean supports(ScrapingConfig config) {
        return "SERIES".equals(config.getScraperType().name());
    }

    private int[] parseSeasonEpisode(String text, String url) {
        int[] result = {1, 1}; // [season, episode] por defecto
        
        // 1. Intentar buscar "NxN" en la URL (ej: /episodio-1x1)
        Pattern p = Pattern.compile("(\\d+)x(\\d+)");
        Matcher m = p.matcher(url.toLowerCase());
        if (m.find()) {
            result[0] = Integer.parseInt(m.group(1));
            result[1] = Integer.parseInt(m.group(2));
            return result;
        }

        // 2. Intentar buscar en el texto si la URL no fue suficiente
        Pattern tp = Pattern.compile("(?i)temporada\\s*(\\d+).*episodio\\s*(\\d+)");
        Matcher tm = tp.matcher(text);
        if (tm.find()) {
            result[0] = Integer.parseInt(tm.group(1));
            result[1] = Integer.parseInt(tm.group(2));
        }
        return result;
    }

    @Override
    public SeriesScrapingResult scrapeSeries(String url, ScrapingConfig config) throws Exception {
        Document doc = browserService.getRenderedDocument(url);
        
        Series series = Series.builder()
                .title(extractTitle(doc, config.getTitleSelector()).replace("Serie ", ""))
                .description(extractText(doc, config.getDescriptionSelector()))
                .poster(extractAttr(doc, config.getThumbnailSelector(), "src"))
                .releaseYear(extractYear(doc, config.getReleaseYearSelector()))
                .url(url)
                .scrapingConfig(config)
                .build();
        
        // Resolve genres
        Set<String> genreNames = extractGenreNames(doc, config.getGenresSelector());
        Set<Genre> genres = genreNames.stream()
                .map(name -> genreRepository.findByName(name)
                        .orElseGet(() -> genreRepository.save(Genre.builder().name(name).build())))
                .collect(Collectors.toSet());
        series.setGenres(genres);
        
        List<SeriesEpisode> episodes = new ArrayList<>();
        Map<SeriesEpisode, List<SeriesEpisodeVideoSource>> episodeVideoSources = new HashMap<>();

        // 1. Obtener temporadas
        Elements seasonLinks = doc.select(config.getSeasonListSelector());
        for (Element seasonLink : seasonLinks) {
            String seasonUrl = seasonLink.attr("abs:href");
            Document seasonDoc = browserService.getRenderedDocument(seasonUrl);
            
            // 2. Obtener episodios
            Elements episodeLinks = seasonDoc.select(".objects-lists .objects-item > a");
            for (Element episodeLink : episodeLinks) {
                String episodeUrl = episodeLink.attr("abs:href");
                Document episodeDoc = browserService.getRenderedDocument(episodeUrl);
                
                String epTitle = extractTitle(episodeDoc, "h1.title");
                int[] se = parseSeasonEpisode(epTitle, episodeUrl);
                // Extraer el backdrop path del documento del episodio
                String backdropPath = extractAttr(episodeDoc, config.getBackdropPathSelector(), "src");

                SeriesEpisode episode = SeriesEpisode.builder()
                        .series(series)
                        .seasonNumber(se[0])
                        .episodeNumber(se[1])
                        .title(epTitle)
                        .backDropPath(backdropPath)
                        .url(episodeUrl)
                        .build();
                
                episodes.add(episode);
                
                // 3. Obtener fuentes de video (soporte para estructura anidada)
                List<SeriesEpisodeVideoSource> sources = new ArrayList<>();
                Elements tabItems = episodeDoc.select("#player .tabs-video > .tab-video-item");
                for (Element item : tabItems) {
                    String language = item.select(".tab-item-name").text()
                            .replaceAll("(?i)Calidad.*", "").trim();
                    
                    Elements serverLinks = item.select("li[role=presentation]");
                    for (Element server : serverLinks) {
                        String serverName = server.select("span").first() != null
                                ? Objects.requireNonNull(server.select("span").first()).text()
                                    .replaceFirst("Servidor ", "").trim()
                                : "Default";
                        
                        sources.add(SeriesEpisodeVideoSource.builder()
                                .episode(episode)
                                .serverName(serverName)
                                .videoUrl(server.attr("data-server"))
                                .language(language)
                                .backDropPath(backdropPath)
                                .build());
                    }
                }
                episodeVideoSources.put(episode, sources);
            }
        }
        
        return SeriesScrapingResult.builder()
                .series(series)
                .episodes(episodes)
                .episodeVideoSources(episodeVideoSources)
                .build();
    }
}
