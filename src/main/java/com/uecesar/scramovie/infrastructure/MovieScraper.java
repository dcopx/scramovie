package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.Content;
import com.uecesar.scramovie.domain.Source;

public interface MovieScraper {
    boolean supports(Source source);
    Content scrapeContent(String url, Source source) throws Exception;
}
