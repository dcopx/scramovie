package com.uecesar.scramovie.dto.content;

import com.uecesar.scramovie.domain.type.ContentType;
import lombok.Data;
import lombok.experimental.SuperBuilder;
import java.util.Set;

@Data
@SuperBuilder
abstract class ContentDTO {
    private Long id;
    private String title;
    private String description;
    private String thumbnail;
    private Integer releaseYear;
    private String url;
    private Set<GenreDTO> genres;
    private ContentType type;
}
