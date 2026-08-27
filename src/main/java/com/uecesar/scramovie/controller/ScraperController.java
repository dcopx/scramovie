package com.uecesar.scramovie.controller;

import com.uecesar.scramovie.service.ScheduledScraperService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/scraper")
@RequiredArgsConstructor
public class ScraperController {

    private final ScheduledScraperService scraperService;

    @PostMapping("/trigger")
    public String triggerScraping() {
        // Ejecutamos en un hilo separado o directamente según necesidad
        // Por ahora, llamada directa bloqueante para control
        scraperService.runScheduledScraping();
        return "Scraping task triggered successfully!";
    }
}
