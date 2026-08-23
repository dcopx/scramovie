package com.uecesar.scramovie.service;

import com.uecesar.scramovie.domain.*;
import com.uecesar.scramovie.infrastructure.MovieScraper;
import com.uecesar.scramovie.repository.ContentRepository;
import com.uecesar.scramovie.repository.SourceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class SyncService {

    private final ContentRepository contentRepository;
    private final SourceRepository sourceRepository;
    private final MovieScraper scraper;

    public SyncService(ContentRepository contentRepository, 
                       SourceRepository sourceRepository,
                       MovieScraper scraper) {
        this.contentRepository = contentRepository;
        this.sourceRepository = sourceRepository;
        this.scraper = scraper;
    }

    @Transactional
    public void syncContent(String url, Long sourceId) throws Exception {
        Source source = sourceRepository.findById(sourceId)
                .orElseThrow(() -> new IllegalArgumentException("Source not found"));

        // Check if content already exists to avoid duplicates
        Optional<Content> existing = contentRepository.findByUrl(url);
        
        if (existing.isPresent()) {
            // Update existing content
            Content content = existing.get();
            // In a real scenario, you would update fields here
            contentRepository.save(content);
        } else {
            // Scrape and save new content
            Content newContent = scraper.scrapeContent(url, source);
            contentRepository.save(newContent);
        }
    }
}
