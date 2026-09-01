package com.uecesar.scramovie.dto.content;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class SeriesDTO extends ContentDTO {
    private Integer seasonsCount;
    private Integer episodesCount;
}
