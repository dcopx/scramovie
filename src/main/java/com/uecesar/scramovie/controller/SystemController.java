package com.uecesar.scramovie.controller;

import com.uecesar.scramovie.service.ScraperService;
import com.uecesar.scramovie.service.SystemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/system")
@RequiredArgsConstructor
public class SystemController {

    private final SystemService systemService;
    private final ScraperService scraperService;

    @PostMapping("/init")
    public ResponseEntity<String> init() {
        systemService.seedDatabase();
        return ResponseEntity.ok("Base de datos inicializada correctamente.");
    }

    @PostMapping("/load")
    public ResponseEntity<String> loadScraping() {
        scraperService.runScraping();
        return ResponseEntity.ok("Scraping ejecutado correctamente.");
    }
}
