package com.uecesar.scramovie;

import com.uecesar.scramovie.domain.Content;
import com.uecesar.scramovie.domain.Source;
import com.uecesar.scramovie.repository.ContentRepository;
import com.uecesar.scramovie.repository.SourceRepository;
import com.uecesar.scramovie.service.SyncService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class SyncServiceIntegrationTest {

    @Autowired
    private SyncService syncService;

    @Autowired
    private ContentRepository contentRepository;

    @Autowired
    private SourceRepository sourceRepository;

    @Test
    void testSyncContentPersistence() throws Exception {
        // Setup a mock source
        Source source = Source.builder()
                .name("Test Source")
                .baseUrl("https://example.com")
                .active(true)
                .build();
        source = sourceRepository.save(source);

        String url = "https://example.com/movie/test";

        // The scraper will be called, but since we cannot scrape a real site easily in test,
        // we might need to mock Jsoup or create a mock scraper.
        // For now, let's see if this context works.
        // This test will likely fail in scrapeContent() because it attempts to connect to a real URL.
    }
}
