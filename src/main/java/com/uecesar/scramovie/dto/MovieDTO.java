package com.uecesar.scramovie.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class MovieDTO extends ContentDTO {
    private String videoUrl;
}
