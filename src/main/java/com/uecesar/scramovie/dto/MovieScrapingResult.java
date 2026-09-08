package com.uecesar.scramovie.dto;

import com.uecesar.scramovie.domain.Movie;
import com.uecesar.scramovie.domain.MovieVideoSource;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class MovieScrapingResult {
    private Movie movie;
    private List<MovieVideoSource> videoSources;
}
