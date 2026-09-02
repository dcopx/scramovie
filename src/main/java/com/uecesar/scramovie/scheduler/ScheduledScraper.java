package com.uecesar.scramovie.scheduler;

import com.uecesar.scramovie.service.ScraperService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ScheduledScraper {

    private final ScraperService scraperService;

    // Run every day at 02:00 AM
    @Scheduled(cron = "0 0 2 * * ?")
    public void runScheduledScraping() {
        scraperService.runScraping();
    }
}
