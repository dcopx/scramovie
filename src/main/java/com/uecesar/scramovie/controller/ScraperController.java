package com.uecesar.scramovie.controller;

import com.uecesar.scramovie.dto.ApiResponse;
import com.uecesar.scramovie.service.ScheduledScraperService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/scraper")
@RequiredArgsConstructor
public class ScraperController {

    private final ScheduledScraperService scraperService;

    @PostMapping("/trigger")
    public ResponseEntity<ApiResponse<String>> triggerScraping() {
        scraperService.runScheduledScraping();
        return ResponseEntity.ok(ApiResponse.success("Scraping task triggered successfully!"));
    }
}
