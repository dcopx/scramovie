package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.Movie;

public interface MovieScraper {
    boolean supports(String url);
    Movie scrapeMovie(String url) throws Exception;
}