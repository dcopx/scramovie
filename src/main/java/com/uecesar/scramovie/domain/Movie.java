package com.uecesar.scramovie.domain;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Movie {
    private String title;
    private String videoUrl;
    private String thumbnail;
}