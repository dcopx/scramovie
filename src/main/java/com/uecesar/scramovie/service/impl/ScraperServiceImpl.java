package com.uecesar.scramovie.service.impl;

import com.uecesar.scramovie.domain.ScrapingConfig;
import com.uecesar.scramovie.domain.type.ScraperType;
import com.uecesar.scramovie.repository.ScrapingConfigRepository;
import com.uecesar.scramovie.infrastructure.CrawlerService;
import com.uecesar.scramovie.service.SyncService;
import com.uecesar.scramovie.service.ScraperService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ScraperServiceImpl implements ScraperService {

    private final ScrapingConfigRepository scrapingConfigRepository;
    private final SyncService syncService;
    private final CrawlerService crawlerService;
    private final ExecutorService executorService = Executors.newFixedThreadPool(10);
    private final Random random = new Random();

    @Override
    public void runScraping() {
        log.info("Starting scraping task...");
        
        List<ScrapingConfig> activeConfigs = scrapingConfigRepository.findByActiveTrue();
        
        for (ScrapingConfig config : activeConfigs) {
            try {
                log.info("Scraping source: {} of type: {}", config.getName(), config.getScraperType());
                
//                if (config.getScraperType() == ScraperType.MOVIE) {
//                    var links = crawlerService.crawlMovieLinks(config);
//                    for (String url : links) {
//                        executorService.submit(() -> {
//                            try {
//                                Thread.sleep(1000 + random.nextInt(2000)); // Delay between 1-3 seconds
//                                syncService.syncMovie(url, config);
//                            } catch (Exception e) {
//                                log.error("Error syncing movie: {}", url, e);
//                            }
//                        });
//                    }
//                } else
                    if (config.getScraperType() == ScraperType.SERIES) {
                    var links = crawlerService.crawlSeriesLinks(config);
                    for (String url : links) {
                        executorService.submit(() -> {
                            try {
                                Thread.sleep(1000 + random.nextInt(2000)); // Delay between 1-3 seconds
                                syncService.syncSeries(url, config);
                            } catch (Exception e) {
                                log.error("Error syncing series: {}", url, e);
                            }
                        });
                    }
                }
            } catch (Exception e) {
                log.error("Error scraping source: {}", config.getName(), e);
            }
        }
        
        log.info("Scraping task finished (tasks submitted).");
    }
}
