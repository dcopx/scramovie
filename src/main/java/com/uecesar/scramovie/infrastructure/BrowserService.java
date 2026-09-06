package com.uecesar.scramovie.infrastructure;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

@Service
public class BrowserService {

    public String getRenderedHtml(String url) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            Page page = browser.newPage();
            page.navigate(url);
            page.waitForLoadState(LoadState.NETWORKIDLE);
            String content = page.content();
            browser.close();
            return content;
        }
    }

    public Document getRenderedDocument(String url) {
        return Jsoup.parse(getRenderedHtml(url));
    }
}
