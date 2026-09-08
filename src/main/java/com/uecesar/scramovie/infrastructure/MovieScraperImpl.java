package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.Movie;
import com.uecesar.scramovie.domain.MovieVideoSource;
import com.uecesar.scramovie.domain.ScrapingConfig;
import com.uecesar.scramovie.dto.MovieScrapingResult;
import lombok.RequiredArgsConstructor;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieScraperImpl extends JsoupExtractor implements MovieScraper {

    private final BrowserService browserService;

    @Override
    public boolean supports(ScrapingConfig config) {
        return "MOVIE".equals(config.getScraperType().name());
    }

    @Override
    public MovieScrapingResult scrapeMovie(String url, ScrapingConfig config) throws Exception {
        Document doc = browserService.getRenderedDocument(url);
        
        Movie movie = Movie.builder()
                .title(extractText(doc, config.getTitleSelector()))
                .description(extractText(doc, config.getDescriptionSelector()))
                .thumbnail(extractAttr(doc, config.getThumbnailSelector(), "src"))
                .releaseYear(extractYear(doc, config.getReleaseYearSelector()))
                .url(url)
                .genres(extractGenres(doc, config.getGenresSelector()))
                .scrapingConfig(config)
                .build();
        
        List<MovieVideoSource> videoSources = new ArrayList<>();
        Elements videoElements = doc.select(config.getVideoUrlSelector());
        for (Element el : videoElements) {
            videoSources.add(MovieVideoSource.builder()
                    .movie(movie)
                    .serverName(el.text()) // Ajustar según el HTML
                    .videoUrl(el.attr("data-server"))
                    .build());
        }
        
        return MovieScrapingResult.builder()
                .movie(movie)
                .videoSources(videoSources)
                .build();
    }
}
