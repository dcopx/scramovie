package com.uecesar.scramovie.service;

import org.springframework.data.domain.Pageable;
import com.uecesar.scramovie.dto.content.HomeContentDTO;

import java.util.List;

public interface HomeService {
    List<HomeContentDTO> getHomeList();
    List<HomeContentDTO> search(String search, Pageable pageable);
    List<HomeContentDTO> getPopular(Pageable pageable);
    List<HomeContentDTO> getRecent(Pageable pageable);

}
