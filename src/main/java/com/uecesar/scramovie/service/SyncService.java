package com.uecesar.scramovie.service;

import com.uecesar.scramovie.domain.*;
import com.uecesar.scramovie.infrastructure.ContentScraper;
import com.uecesar.scramovie.repository.HomeRepository;
import com.uecesar.scramovie.repository.SourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SyncService {

    private final HomeRepository homeRepository;
    private final SourceRepository sourceRepository;
    private final ContentScraper scraper;

    @Transactional
    public void syncContent(String url, Long sourceId) throws Exception {
        Source source = sourceRepository.findById(sourceId)
                .orElseThrow(() -> new IllegalArgumentException("Source not found"));

        // Check if content already exists to avoid duplicates
        Optional<Content> existing = homeRepository.findByUrl(url);
        
        if (existing.isPresent()) {
            // Update existing content
            Content content = existing.get();
            // In a real scenario, you would update fields here
            homeRepository.save(content);
        } else {
            // Scrape and save new content
            Content newContent = scraper.scrapeContent(url, source);
            homeRepository.save(newContent);
        }
    }
}
