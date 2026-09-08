package com.uecesar.scramovie.controller;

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

    @PostMapping("/load")
    public ResponseEntity<String> loadScraping() {
        systemService.loadScrapingInfo();
        return ResponseEntity.ok("Scraping ejecutado correctamente.");
    }
}
