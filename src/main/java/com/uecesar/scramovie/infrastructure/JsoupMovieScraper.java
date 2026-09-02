package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.*;
import com.uecesar.scramovie.dto.content.HomeContentDTO;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@org.springframework.context.annotation.Primary
public class JsoupMovieScraper implements MovieScraper {

    private static final int TIMEOUT_MS = 30000; // Increased to 30 seconds

    @Override
    public boolean supports(Source source) {
        return source.getBaseUrl() != null && !source.getBaseUrl().isEmpty();
    }

    @Override
    public List<HomeContentDTO> scrapeList(Source source) throws Exception {
        // JsoupMovieScraper might not need to implement this if it only handles content scraping, 
        // or we could implement a default behavior.
        throw new UnsupportedOperationException("JsoupMovieScraper does not support listing scraping.");
    }

    @Override
    public Content scrapeContent(String url, Source source) throws Exception {
        Document doc = Jsoup.connect(url)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .timeout(TIMEOUT_MS)
                .get();

        String title = extractText(doc, source.getTitleSelector());
        String description = extractText(doc, source.getDescriptionSelector());
        String thumbnail = extractAttr(doc, source.getThumbnailSelector(), "src");
        
        String releaseYearStr = extractText(doc, source.getReleaseYearSelector());
        Integer releaseYear = (releaseYearStr != null && releaseYearStr.matches("\\d+")) ? Integer.parseInt(releaseYearStr) : null;

        Set<Genre> genres = extractEntities(doc, source.getGenresSelector(), name -> Genre.builder().name(name).build());

        return Movie.builder()
                .title(title)
                .description(description)
                .thumbnail(thumbnail)
                .releaseYear(releaseYear)
                .url(url)
                .genres(genres)
                .videoUrl(extractAttr(doc, source.getVideoUrlSelector(), "src"))
                .build();
    }

    private String extractText(Document doc, String selector) {
        if (selector == null || selector.isEmpty()) return null;
        Element el = doc.select(selector).first();
        return el != null ? el.text() : null;
    }

    private String extractAttr(Document doc, String selector, String attr) {
        if (selector == null || selector.isEmpty()) return null;
        Element el = doc.select(selector).first();
        return el != null ? el.attr(attr) : null;
    }

    private <T> Set<T> extractEntities(Document doc, String selector, java.util.function.Function<String, T> constructor) {
        if (selector == null || selector.isEmpty()) return java.util.Collections.emptySet();
        return Arrays.stream(doc.select(selector).text().split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(constructor)
                .collect(Collectors.toSet());
    }
}
