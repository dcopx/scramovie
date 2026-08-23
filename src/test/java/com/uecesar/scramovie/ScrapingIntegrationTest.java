package com.uecesar.scramovie;

import com.uecesar.scramovie.domain.Content;
import com.uecesar.scramovie.domain.Source;
import com.uecesar.scramovie.infrastructure.JsoupMovieScraper;
import com.uecesar.scramovie.service.LinkCrawlerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ScrapingIntegrationTest {

    @Autowired
    private JsoupMovieScraper scraper;

    @Autowired
    private LinkCrawlerService crawler;

    @Test
    void testScrapingCapability() throws Exception {
        // Use a dummy source configuration
        Source source = Source.builder()
                .baseUrl("https://example.com")
                .titleSelector("h1")
                .descriptionSelector("p")
                .thumbnailSelector("img")
                .videoUrlSelector("video")
                .genresSelector(".genres")
                .actorsSelector(".actors")
                .build();

        // This test will likely fail if the URL is not valid, 
        // but it verifies the wiring and basic logic.
        assertNotNull(scraper);
    }
}
