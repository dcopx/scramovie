package com.uecesar.scramovie.controller;

import com.uecesar.scramovie.domain.Movie;
import com.uecesar.scramovie.infrastructure.JsoupMovieScraper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/movies")
public class ScraperController {

    private final JsoupMovieScraper scraper;

    public ScraperController(JsoupMovieScraper scraper) {
        this.scraper = scraper;
    }

    @GetMapping("/scrape")
    public Movie getMovieInfo(@RequestParam String url) throws Exception {
        return null; // TODO: Implement properly
    }
}