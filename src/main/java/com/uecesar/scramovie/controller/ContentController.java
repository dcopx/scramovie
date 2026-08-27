package com.uecesar.scramovie.controller;

import com.uecesar.scramovie.domain.Content;
import com.uecesar.scramovie.dto.ApiResponse;
import com.uecesar.scramovie.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/content")
@RequiredArgsConstructor
public class ContentController {

    private final ContentRepository contentRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<Content>>> getAllContent(@PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(contentRepository.findAll(pageable)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<Content>>> searchContent(@RequestParam String title, @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(contentRepository.findByTitleContainingIgnoreCase(title, pageable)));
    }

    @GetMapping("/popular")
    public ResponseEntity<ApiResponse<Page<Content>>> getPopularContent(@PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(contentRepository.findAllByOrderByViewsDesc(pageable)));
    }

    @GetMapping("/recent")
    public ResponseEntity<ApiResponse<Page<Content>>> getRecentContent(@PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(contentRepository.findAllByOrderByUpdatedAtDesc(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Content>> getContent(@PathVariable Long id) {
        return contentRepository.findById(id)
                .map(content -> {
                    content.setViews(content.getViews() + 1);
                    return ResponseEntity.ok(ApiResponse.success(contentRepository.save(content)));
                })
                .orElse(ResponseEntity.status(404).body(ApiResponse.error(404, "Contenido no encontrado")));
    }
}
