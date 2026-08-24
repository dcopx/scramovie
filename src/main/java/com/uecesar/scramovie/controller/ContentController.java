package com.uecesar.scramovie.controller;

import com.uecesar.scramovie.domain.Content;
import com.uecesar.scramovie.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/content")
@RequiredArgsConstructor
public class ContentController {

    private final ContentRepository contentRepository;

    @GetMapping
    public Page<Content> getAllContent(@PageableDefault(size = 20) Pageable pageable) {
        return contentRepository.findAll(pageable);
    }

    @GetMapping("/search")
    public Page<Content> searchContent(@RequestParam String title, @PageableDefault(size = 20) Pageable pageable) {
        return contentRepository.findByTitleContainingIgnoreCase(title, pageable);
    }

    @GetMapping("/popular")
    public Page<Content> getPopularContent(@PageableDefault(size = 20) Pageable pageable) {
        return contentRepository.findAllByOrderByViewsDesc(pageable);
    }

    @GetMapping("/recent")
    public Page<Content> getRecentContent(@PageableDefault(size = 20) Pageable pageable) {
        return contentRepository.findAllByOrderByUpdatedAtDesc(pageable);
    }

    @GetMapping("/{id}")
    public Content getContent(@PathVariable Long id) {
        Content content = contentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Content not found"));
        content.setViews(content.getViews() + 1);
        return contentRepository.save(content);
    }
}
