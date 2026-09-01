package com.uecesar.scramovie.dto.content;

import com.uecesar.scramovie.domain.type.ContentType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HomeContentDTO {
    private Long id;
    private String title;
    private String posterUrl;
    private String rating;
    private String contentUrl;
    private ContentType type;
}
