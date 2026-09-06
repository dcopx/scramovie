package com.uecesar.scramovie.infrastructure;

import lombok.RequiredArgsConstructor;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CrawlerService {

    private final BrowserService browserService;

    public Set<String> crawlAllMovieLinks(String startUrl, String nextButtonSelector) throws IOException {
        Set<String> allMovieLinks = new HashSet<>();
        String currentUrl = startUrl;

        while (currentUrl != null) {
            Document doc = browserService.getRenderedDocument(currentUrl);

            // Extract links from current page
            Elements links = doc.select("a[href]");
            for (Element link : links) {
                String absUrl = link.attr("abs:href");
                if (absUrl.contains("/pelicula/") || absUrl.contains("/serie/")) {
                    allMovieLinks.add(absUrl);
                }
            }

            // Find next page
            Element nextButton = doc.select(nextButtonSelector).first();
            if (nextButton != null) {
                currentUrl = nextButton.attr("abs:href");
            } else {
                currentUrl = null;
            }
        }

        return allMovieLinks;
    }
}
