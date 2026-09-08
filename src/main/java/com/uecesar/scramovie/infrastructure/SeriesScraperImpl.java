package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.*;
import com.uecesar.scramovie.dto.SeriesScrapingResult;
import lombok.RequiredArgsConstructor;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SeriesScraperImpl extends JsoupExtractor implements SeriesScraper {

    private final BrowserService browserService;

    @Override
    public boolean supports(ScrapingConfig config) {
        return "SERIES".equals(config.getScraperType().name());
    }

    @Override
    public SeriesScrapingResult scrapeSeries(String url, ScrapingConfig config) throws Exception {
        Document doc = browserService.getRenderedDocument(url);
        
        Series series = Series.builder()
                .title(extractText(doc, config.getTitleSelector()))
                .description(extractText(doc, config.getDescriptionSelector()))
                .thumbnail(extractAttr(doc, config.getThumbnailSelector(), "src"))
                .releaseYear(extractYear(doc, config.getReleaseYearSelector()))
                .url(url)
                .genres(extractGenres(doc, config.getGenresSelector()))
                .scrapingConfig(config)
                .build();
        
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
                
                SeriesEpisode episode = SeriesEpisode.builder()
                        .series(series)
                        .title(extractText(episodeDoc, "h1.title")) // Selector simplificado para ejemplo
                        .url(episodeUrl)
                        .build();
                
                episodes.add(episode);
                
                // 3. Obtener fuentes de video
                List<SeriesEpisodeVideoSource> sources = new ArrayList<>();
                Elements videoElements = episodeDoc.select(".tab-video-item li[data-server]");
                for (Element el : videoElements) {
                    sources.add(SeriesEpisodeVideoSource.builder()
                            .episode(episode)
                            .serverName(el.text())
                            .videoUrl(el.attr("data-server"))
                            .build());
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
