package com.uecesar.scramovie.repository;

import com.uecesar.scramovie.domain.Series;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SeriesRepository extends JpaRepository<Series, Long> {
    Optional<Series> findByUrl(String url);
    Page<Series> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    Page<Series> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
