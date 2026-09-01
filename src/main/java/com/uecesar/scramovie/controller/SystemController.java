package com.uecesar.scramovie.controller;

import com.uecesar.scramovie.dto.ApiResponse;
import com.uecesar.scramovie.scheduler.ScheduledScraperService;
import com.uecesar.scramovie.service.SystemService;
import com.uecesar.scramovie.service.impl.SystemInitServiceImpl;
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

    @PostMapping("/init")
    public ResponseEntity<String> init() {
        systemService.seedDatabase();
        return ResponseEntity.ok("Base de datos inicializada correctamente.");
    }

    @PostMapping("/load")
    public ResponseEntity<String> loadScraping() {
        systemService.loadScrapingInfo();
        return ResponseEntity.ok("Se ejecutó el scrapping");
    }
}
