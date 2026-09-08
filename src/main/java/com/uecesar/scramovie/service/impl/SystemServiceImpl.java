package com.uecesar.scramovie.service.impl;

import com.uecesar.scramovie.service.ScraperService;
import com.uecesar.scramovie.service.SystemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SystemServiceImpl implements SystemService {

    private final ScraperService scraperService;

    @Override
    public void loadScrapingInfo() {
        scraperService.runScraping();
    }
}
