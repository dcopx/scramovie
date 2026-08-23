package com.uecesar.scramovie.dto;

import lombok.*;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieDTO {
    private Long id;
    private String title;
    private String description;
    private String thumbnail;
    private Integer releaseYear;
    private String url;
    private Set<GenreDTO> genres;
    private Set<ActorDTO> actors;
    private String videoUrl;
    private Integer duration;
}
