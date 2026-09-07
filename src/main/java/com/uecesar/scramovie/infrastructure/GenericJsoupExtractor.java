package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.*;
import com.uecesar.scramovie.domain.type.ContentType;
import com.uecesar.scramovie.dto.content.HomeContentDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@Slf4j
@org.springframework.context.annotation.Primary
@RequiredArgsConstructor
public class GenericJsoupExtractor extends JsoupExtractor implements ContentScraper {

    private final BrowserService browserService;

    @Override
    public boolean supports(Source source) {
        // If the source has list item selector configured, it's generic enough for this scraper
        return source.getListItemSelector() != null;
    }

    @Override
    public Content scrapeContent(String url, Source source) throws Exception {
        Document doc = browserService.getRenderedDocument(url);

        String title = extractText(doc, source.getTitleSelector());
        String description = extractText(doc, source.getDescriptionSelector());
        String thumbnail = extractAttr(doc, source.getThumbnailSelector(), "src");
        Integer releaseYear = extractYear(doc, source.getReleaseYearSelector());
        Set<Genre> genres = extractGenres(doc, source.getGenresSelector());

        log.debug("Scraped Generic Content - URL: {}, Title: {}", url, title);

        if (url.contains("/serie/")) {
            return Series.builder()
                    .title(title)
                    .description(description)
                    .thumbnail(thumbnail)
                    .releaseYear(releaseYear)
                    .url(url)
                    .genres(genres)
                    .build();
        } else {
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
    }
}
