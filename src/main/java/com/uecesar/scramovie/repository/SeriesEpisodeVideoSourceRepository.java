package com.uecesar.scramovie.repository;

import com.uecesar.scramovie.domain.SeriesEpisodeVideoSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeriesEpisodeVideoSourceRepository extends JpaRepository<SeriesEpisodeVideoSource, Long> {
    List<SeriesEpisodeVideoSource> findByEpisodeId(Long episodeId);
}
