package com.uecesar.scramovie.controller;

import com.uecesar.scramovie.dto.ApiResponse;
import com.uecesar.scramovie.dto.ContentDTO;
import com.uecesar.scramovie.mapper.ContentMapper;
import com.uecesar.scramovie.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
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
    private final ContentMapper contentMapper;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<ContentDTO>>> getAllContent(
            @ParameterObject
            @PageableDefault(size = 20) Pageable pageable) {
        Page<ContentDTO> page = contentRepository.findAll(pageable).map(contentMapper::toDTO);
        return ResponseEntity.ok(ApiResponse.success(page));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<ContentDTO>>> searchContent(
            @RequestParam String title,
            @ParameterObject
            @PageableDefault(size = 20) Pageable pageable) {
        Page<ContentDTO> page = contentRepository.findByTitleContainingIgnoreCase(title, pageable).map(contentMapper::toDTO);
        return ResponseEntity.ok(ApiResponse.success(page));
    }

    @GetMapping("/popular")
    public ResponseEntity<ApiResponse<Page<ContentDTO>>> getPopularContent(
            @ParameterObject
            @PageableDefault(size = 20) Pageable pageable) {
        Page<ContentDTO> page = contentRepository.findAllByOrderByViewsDesc(pageable).map(contentMapper::toDTO);
        return ResponseEntity.ok(ApiResponse.success(page));
    }

    @GetMapping("/recent")
    public ResponseEntity<ApiResponse<Page<ContentDTO>>> getRecentContent(
            @ParameterObject
            @PageableDefault(size = 20) Pageable pageable) {
        Page<ContentDTO> page = contentRepository.findAllByOrderByUpdatedAtDesc(pageable).map(contentMapper::toDTO);
        return ResponseEntity.ok(ApiResponse.success(page));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ContentDTO>> getContent(@PathVariable Long id) {
        return contentRepository.findById(id)
                .map(content -> {
                    content.setViews(content.getViews() + 1);
                    return ResponseEntity.ok(ApiResponse.success(contentMapper.toDTO(contentRepository.save(content))));
                })
                .orElse(ResponseEntity.status(404).body(ApiResponse.error(404, "Contenido no encontrado")));
    }
}
