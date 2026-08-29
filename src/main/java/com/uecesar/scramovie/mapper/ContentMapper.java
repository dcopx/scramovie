package com.uecesar.scramovie.mapper;

import com.uecesar.scramovie.domain.*;
import com.uecesar.scramovie.dto.*;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class ContentMapper {

    public ContentDTO toDTO(Content content) {
        if (content instanceof Movie movie) {
            return MovieDTO.builder()
                    .id(movie.getId())
                    .title(movie.getTitle())
                    .description(movie.getDescription())
                    .thumbnail(movie.getThumbnail())
                    .releaseYear(movie.getReleaseYear())
                    .url(movie.getUrl())
                    .genres(content.getGenres().stream().map(g -> new GenreDTO(g.getId(), g.getName())).collect(Collectors.toSet()))
                    .actors(content.getActors().stream().map(a -> new ActorDTO(a.getId(), a.getName())).collect(Collectors.toSet()))
                    .type("MOVIE")
                    .videoUrl(movie.getVideoUrl())
                    .build();
        } else if (content instanceof Series series) {
            return SeriesDTO.builder()
                    .id(series.getId())
                    .title(series.getTitle())
                    .description(series.getDescription())
                    .thumbnail(series.getThumbnail())
                    .releaseYear(series.getReleaseYear())
                    .url(series.getUrl())
                    .genres(content.getGenres().stream().map(g -> new GenreDTO(g.getId(), g.getName())).collect(Collectors.toSet()))
                    .actors(content.getActors().stream().map(a -> new ActorDTO(a.getId(), a.getName())).collect(Collectors.toSet()))
                    .type("SERIES")
                    .seasonsCount(series.getSeasonsCount())
                    .episodesCount(series.getEpisodesCount())
                    .build();
        }
        return null;
    }
}
