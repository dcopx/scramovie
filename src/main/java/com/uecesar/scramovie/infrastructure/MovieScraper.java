package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.ScrapingConfig;
import com.uecesar.scramovie.dto.MovieScrapingResult;

public interface MovieScraper {
    boolean supports(ScrapingConfig config);
    MovieScrapingResult scrapeMovie(String url, ScrapingConfig config) throws Exception;
}

