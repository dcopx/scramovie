package com.uecesar.scramovie.dto.content;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class MovieDTO extends ContentDTO {
    private String videoUrl;
}
