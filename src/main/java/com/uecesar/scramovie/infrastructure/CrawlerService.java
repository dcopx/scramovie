package com.uecesar.scramovie.infrastructure;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

@Service
public class CrawlerService {

    public Set<String> crawlAllMovieLinks(String startUrl, String nextButtonSelector) throws IOException {
        Set<String> allMovieLinks = new HashSet<>();
        String currentUrl = startUrl;

        while (currentUrl != null) {
            Document doc = Jsoup.connect(currentUrl)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .timeout(10000)
                    .get();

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
