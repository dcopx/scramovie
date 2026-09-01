package com.uecesar.scramovie.mapper;

import com.uecesar.scramovie.domain.Series;
import com.uecesar.scramovie.domain.type.ContentType;
import com.uecesar.scramovie.dto.content.GenreDTO;
import com.uecesar.scramovie.dto.content.SeriesDTO;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class SeriesContentMapper {

    public SeriesDTO toDTO(Series series) {
        return SeriesDTO.builder()
                .id(series.getId())
                .title(series.getTitle())
                .description(series.getDescription())
                .thumbnail(series.getThumbnail())
                .releaseYear(series.getReleaseYear())
                .url(series.getUrl())
                .genres(series.getGenres().stream().map(g -> new GenreDTO(g.getId(), g.getName())).collect(Collectors.toSet()))
                .type(ContentType.SERIES)
                .seasonsCount(series.getSeasonsCount())
                .episodesCount(series.getEpisodesCount())
                .build();
    }
}
