package com.uecesar.scramovie.repository;

import com.uecesar.scramovie.domain.Content;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HomeRepository extends JpaRepository<Content, Long> {
    Optional<Content> findByUrl(String url);
    Page<Content> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    Page<Content> findAllByOrderByViewsDesc(Pageable pageable);
    Page<Content> findAllByOrderByUpdatedAtDesc(Pageable pageable);
}
