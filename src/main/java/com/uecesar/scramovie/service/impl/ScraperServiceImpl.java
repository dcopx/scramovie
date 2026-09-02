package com.uecesar.scramovie.service.impl;

import com.uecesar.scramovie.domain.Source;
import com.uecesar.scramovie.repository.SourceRepository;
import com.uecesar.scramovie.infrastructure.CrawlerService;
import com.uecesar.scramovie.service.SyncService;
import com.uecesar.scramovie.service.ScraperService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ScraperServiceImpl implements ScraperService {

    private final SourceRepository sourceRepository;
    private final SyncService syncService;
    private final CrawlerService crawlerService;

    @Override
    public void runScraping() {
        log.info("Starting scraping task...");
        List<Source> activeSources = sourceRepository.findAll().stream()
                .filter(Source::isActive)
                .toList();

        for (Source source : activeSources) {
            try {
                log.info("Scraping source: {}", source.getName());
                var links = crawlerService.crawlAllMovieLinks(source.getBaseUrl(), "a.next");
                for (String url : links) {
                    syncService.syncContent(url, source.getId());
                }
            } catch (Exception e) {
                log.error("Error scraping source: {}", source.getName(), e);
            }
        }
        log.info("Scraping task finished.");
    }
}
