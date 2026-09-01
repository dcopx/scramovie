package com.uecesar.scramovie.mapper;

import com.uecesar.scramovie.domain.Content;
import com.uecesar.scramovie.dto.content.HomeContentDTO;
import org.springframework.stereotype.Component;

@Component
public class HomeContentMapper {

    public HomeContentDTO toDTO(Content content) {
        return HomeContentDTO.builder()
                .id(content.getId())
                .title(content.getTitle())
                .posterUrl(content.getThumbnail())
                .contentUrl(content.getUrl())
                .build();
    }
}
