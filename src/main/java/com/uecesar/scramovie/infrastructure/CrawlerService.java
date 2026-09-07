package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.Source;
import lombok.RequiredArgsConstructor;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class CrawlerService {

    private final BrowserService browserService;

    public Set<String> crawlAllMovieLinks(Source source) throws IOException {
        Set<String> allMovieLinks = new HashSet<>();
        String currentUrl = source.getBaseUrl();
        Pattern urlPattern = Pattern.compile(source.getContentUrlPattern());

        while (currentUrl != null) {
            Document doc = browserService.getRenderedDocument(currentUrl);

            // Extract links from current page using configured selector
            Elements links = doc.select(source.getLinkExtractorSelector());
            for (Element link : links) {
                String absUrl = link.attr("abs:href");
                if (urlPattern.matcher(absUrl).matches()) {
                    allMovieLinks.add(absUrl);
                }
            }

            // Find next page using configured selector
            Element nextButton = doc.select(source.getPaginationSelector()).first();
            if (nextButton != null) {
                currentUrl = nextButton.attr("abs:href");
            } else {
                currentUrl = null;
            }
        }

        return allMovieLinks;
    }
}
