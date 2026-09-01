package com.uecesar.scramovie.scheduler;

import com.uecesar.scramovie.domain.Source;
import com.uecesar.scramovie.repository.SourceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ScheduledScraperService {

    private final SourceRepository sourceRepository;
    private final SyncService syncService;
    private final LinkCrawlerService linkCrawlerService;

    // Run every day at 02:00 AM
    @Scheduled(cron = "0 0 2 * * ?")
    public void runScheduledScraping() {
        log.info("Starting scheduled scraping task...");
        List<Source> activeSources = sourceRepository.findAll().stream()
                .filter(Source::isActive)
                .toList();

        for (Source source : activeSources) {
            try {
                log.info("Scraping source: {}", source.getName());
                // In a real scenario, this needs a more complex crawler logic
                // For now, we assume we crawl links and then sync content
                var links = linkCrawlerService.crawlAllMovieLinks(source.getBaseUrl(), "a.next");
                for (String url : links) {
                    syncService.syncContent(url, source.getId());
                }
            } catch (Exception e) {
                log.error("Error scraping source: {}", source.getName(), e);
            }
        }
        log.info("Scheduled scraping task finished.");
    }
}
