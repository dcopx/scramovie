package com.uecesar.scramovie.repository;

import com.uecesar.scramovie.domain.ScrapingConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScrapingConfigRepository extends JpaRepository<ScrapingConfig, Long> {
    List<ScrapingConfig> findByActiveTrue();
}
