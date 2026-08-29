package com.uecesar.scramovie.dto;

import lombok.Data;
import lombok.experimental.SuperBuilder;
import java.util.Set;

@Data
@SuperBuilder
public abstract class ContentDTO {
    private Long id;
    private String title;
    private String description;
    private String thumbnail;
    private Integer releaseYear;
    private String url;
    private Set<GenreDTO> genres;
    private Set<ActorDTO> actors;
    private String type;
}
