package com.uecesar.scramovie.service.impl;

import com.uecesar.scramovie.dto.content.HomeContentDTO;
import com.uecesar.scramovie.service.HomeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class HomeServiceImpl implements HomeService {

    @Override
    public List<HomeContentDTO> getHome() {
        return List.of();
    }

    @Override
    public List<HomeContentDTO> search(String search, Pageable pageable) {
        return List.of();
    }

    @Override
    public List<HomeContentDTO> getPopular(Pageable pageable) {
        return List.of();
    }

    @Override
    public List<HomeContentDTO> getRecent(Pageable pageable) {
        return List.of();
    }
}
