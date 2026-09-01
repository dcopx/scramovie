package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.Content;
import com.uecesar.scramovie.domain.Source;
import com.uecesar.scramovie.dto.content.HomeContentDTO;

import java.util.List;

public interface MovieScraper {
    boolean supports(Source source);
    Content scrapeContent(String url, Source source) throws Exception;
    List<HomeContentDTO> scrapeList(Source source) throws Exception;
}
