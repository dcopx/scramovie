package com.uecesar.scramovie.mapper;

import com.uecesar.scramovie.domain.Content;
import com.uecesar.scramovie.domain.Movie;
import com.uecesar.scramovie.domain.type.ContentType;
import com.uecesar.scramovie.dto.content.GenreDTO;
import com.uecesar.scramovie.dto.content.MovieDTO;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class MovieContentMapper {

    public MovieDTO toDTO(Movie movie) {
        return MovieDTO.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .description(movie.getDescription())
                .thumbnail(movie.getThumbnail())
                .releaseYear(movie.getReleaseYear())
                .url(movie.getUrl())
                .genres(movie.getGenres().stream().map(g -> new GenreDTO(g.getId(), g.getName())).collect(Collectors.toSet()))
                .type(ContentType.MOVIE)
                .videoUrl(movie.getVideoUrl())
                .build();
    }

    public boolean supports(Content content) {
        return content instanceof Movie;
    }
}
