package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.Movie;
import com.uecesar.scramovie.domain.MovieVideoSource;
import com.uecesar.scramovie.domain.ScrapingConfig;
import com.uecesar.scramovie.domain.Genre;
import com.uecesar.scramovie.dto.MovieScrapingResult;
import com.uecesar.scramovie.repository.GenreRepository;
import lombok.RequiredArgsConstructor;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovieScraperImpl extends JsoupExtractor implements MovieScraper {

    private final BrowserService browserService;
    private final GenreRepository genreRepository;

    @Override
    public boolean supports(ScrapingConfig config) {
        return "MOVIE".equals(config.getScraperType().name());
    }

    @Override
    public MovieScrapingResult scrapeMovie(String url, ScrapingConfig config) throws Exception {
        Document doc = browserService.getRenderedDocument(url);

        Movie movie = Movie.builder()
                .title(extractTitle(doc, config.getTitleSelector()))
                .rating(extractRating(doc, config.getTitleSelector()))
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
        movie.setGenres(genres);

        List<MovieVideoSource> videoSources = new ArrayList<>();
        String backdropPath = extractAttr(doc, config.getBackdropPathSelector(), "src");

        // Extraer fuentes de video dentro de #player .tabs-video
        Elements tabItems = doc.select(config.getVideoUrlSelector());
        for (Element item : tabItems) {
            // Extraer nombre del idioma/tipo (limpiando texto de calidad si existe)
            String language = item.select(".tab-item-name").text()
                    .replaceAll("(?i)Calidad.*", "").trim();

            Elements serverLinks = item.select("li[role=presentation]");
            for (Element server : serverLinks) {
                // Seleccionar nombre del servidor
                String serverName = server.select("span").first() != null ? server.select("span").first().text().trim() : "Default";

                videoSources.add(MovieVideoSource.builder()
                        .movie(movie)
                        .serverName(serverName)
                        .videoUrl(server.attr("data-server"))
                        .language(language)
                        .backDropPath(backdropPath)
                        .build());
            }
        }

        return MovieScrapingResult.builder()
                .movie(movie)
                .videoSources(videoSources)
                .build();
        }
}
