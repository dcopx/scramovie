package com.uecesar.scramovie.dto.content;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class MovieDTO extends ContentDTO {
    private List<String> videoUrl;
}
