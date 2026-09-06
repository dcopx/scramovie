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
    private final java.util.concurrent.ExecutorService executorService = java.util.concurrent.Executors.newFixedThreadPool(10);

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
                
                // Using custom thread pool to process links in parallel
                var tasks = links.stream()
                        .map(url -> (Runnable) () -> {
                            try {
                                syncService.syncContent(url, source.getId());
                            } catch (Exception e) {
                                log.error("Error syncing content: {}", url, e);
                            }
                        })
                        .toList();

                for (Runnable task : tasks) {
                    executorService.submit(task);
                }
            } catch (Exception e) {
                log.error("Error scraping source: {}", source.getName(), e);
            }
        }
        log.info("Scraping task finished (tasks submitted).");
    }
}
