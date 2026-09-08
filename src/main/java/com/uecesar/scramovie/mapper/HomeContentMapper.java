package com.uecesar.scramovie.mapper;

import com.uecesar.scramovie.domain.Movie;
import com.uecesar.scramovie.domain.Series;
import com.uecesar.scramovie.dto.content.HomeContentDTO;
import org.springframework.stereotype.Component;

@Component
public class HomeContentMapper {

    public HomeContentDTO movieToDTO(Movie movie) {
        return HomeContentDTO.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .posterUrl(movie.getThumbnail())
                .contentUrl(movie.getUrl())
                .build();
    }

    public HomeContentDTO seriesToDTO(Series series) {
        return HomeContentDTO.builder()
                .id(series.getId())
                .title(series.getTitle())
                .posterUrl(series.getThumbnail())
                .contentUrl(series.getUrl())
                .build();
    }
}
