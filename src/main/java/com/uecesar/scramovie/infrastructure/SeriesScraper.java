package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.ScrapingConfig;
import com.uecesar.scramovie.dto.SeriesScrapingResult;

public interface SeriesScraper {
    boolean supports(ScrapingConfig config);
    SeriesScrapingResult scrapeSeries(String url, ScrapingConfig config) throws Exception;
}
