package com.uecesar.scramovie.controller;

import com.uecesar.scramovie.dto.ApiResponse;
import com.uecesar.scramovie.dto.content.HomeContentDTO;
import com.uecesar.scramovie.service.HomeService;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/home")
@RequiredArgsConstructor
public class HomeController {

    private final HomeService homeService;

    @GetMapping()
    public ResponseEntity<ApiResponse<List<HomeContentDTO>>> getHomeList() {
        return ResponseEntity.ok(ApiResponse.success(homeService.getHomeList()));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<HomeContentDTO>>> searchContent(
            @RequestParam String title,
            @ParameterObject
            @PageableDefault(size = 20) Pageable pageable
    ) {
        return ResponseEntity.ok(ApiResponse.success(homeService.search(title, pageable)));
    }

    @GetMapping("/popular")
    public ResponseEntity<ApiResponse<List<HomeContentDTO>>> getPopularContent(
            @ParameterObject
            @PageableDefault(size = 20) Pageable pageable
    ) {
        return ResponseEntity.ok(ApiResponse.success(homeService.getPopular(pageable)));
    }

    @GetMapping("/recent")
    public ResponseEntity<ApiResponse<List<HomeContentDTO>>> getRecentContent(
            @ParameterObject
            @PageableDefault(size = 20) Pageable pageable
    ) {
        return ResponseEntity.ok(ApiResponse.success(homeService.getRecent(pageable)));
    }
}
