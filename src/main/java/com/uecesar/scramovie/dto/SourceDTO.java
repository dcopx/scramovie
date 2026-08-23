package com.uecesar.scramovie.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SourceDTO {
    private Long id;
    private String name;
    private String baseUrl;
    private boolean active;
    private String movieUrlPattern;
    private String titleSelector;
    private String videoUrlSelector;
    private String thumbnailSelector;
    private String descriptionSelector;
    private String releaseYearSelector;
    private String genresSelector;
    private String actorsSelector;
}
