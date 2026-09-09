package com.uecesar.scramovie.infrastructure;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class BrowserService {

    private Playwright playwright;
    private Browser browser;

    @PostConstruct
    public void init() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
    }

    @PreDestroy
    public void close() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    public String getRenderedHtml(String url) {
        return getRenderedHtmlWithRetry(url, 3);
    }

    private synchronized String getRenderedHtmlWithRetry(String url, int retries) {
        for (int i = 0; i < retries; i++) {
            // Using synchronized block to create the page safely
            try (Page page = browser.newPage()) {
                page.navigate(url);
                page.waitForLoadState(LoadState.NETWORKIDLE);
                return page.content();
            } catch (Exception e) {
                log.warn("Attempt {} failed for URL: {}. Error: {}", i + 1, url, e.getMessage());
                if (i == retries - 1) {
                    log.error("All retries failed for URL: {}", url);
                    throw e;
                }
                try { Thread.sleep(2000); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
            }
        }
        return "";
    }

    public Document getRenderedDocument(String url) {
        return Jsoup.parse(getRenderedHtml(url));
    }
}
