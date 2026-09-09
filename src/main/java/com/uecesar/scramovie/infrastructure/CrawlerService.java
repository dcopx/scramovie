package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.Movie;
import com.uecesar.scramovie.domain.Series;
import com.uecesar.scramovie.domain.ScrapingConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

@Service
@Slf4j
@RequiredArgsConstructor
public class CrawlerService {

    private final BrowserService browserService;

    // TODO: Remove this limit before production
    private static final int MAX_PAGES = 1;

    public Set<String> crawlMovieLinks(ScrapingConfig config) {
        return crawlLinks(config);
    }

    public Set<String> crawlSeriesLinks(ScrapingConfig config) {
        return crawlLinks(config);
    }

    private Set<String> crawlLinks(ScrapingConfig config) {
        Set<String> allLinks = new HashSet<>();
        String currentUrl = config.getStartUrl();
        if (config.getContentUrlPattern() == null) {
            log.warn("Content URL pattern is null for source: {}. Skipping.", config.getName());
            return allLinks;
        }
        Pattern urlPattern = Pattern.compile(config.getContentUrlPattern());

        int pagesCrawled = 0;
        while (currentUrl != null && pagesCrawled < MAX_PAGES) {
            pagesCrawled++;
            log.info("Crawling page {}/{} for source: {}", pagesCrawled, MAX_PAGES, config.getName());
            try {
                Document doc = browserService.getRenderedDocument(currentUrl);

                Elements links = doc.select(config.getLinkExtractorSelector());
                log.debug("Total links found in page: {}", links.size());
                int passedCount = 0;
                int rejectedCount = 0;
                for (Element link : links) {
                    String absUrl = link.attr("abs:href");
                    if (urlPattern.matcher(absUrl).matches()) {
                        allLinks.add(absUrl);
                        passedCount++;
                    } else {
                        log.debug("URL rejected by regex filter: {}", absUrl);
                        rejectedCount++;
                    }
                }
                log.debug("Links passed regex filter: {}, rejected: {}", passedCount, rejectedCount);

                Element nextButton = doc.select(config.getPaginationSelector()).first();
                if (nextButton != null) {
                    currentUrl = nextButton.attr("abs:href");
                    log.debug("Next page found: {}", currentUrl);
                } else {
                    log.debug("No next page button found with selector: {}", config.getPaginationSelector());
                    currentUrl = null;
                }
            } catch (Exception e) {
                log.error("Failed to scrape page: {}. Stopping this source.", currentUrl, e);
                break;
            }
        }
        return allLinks;
    }
}
