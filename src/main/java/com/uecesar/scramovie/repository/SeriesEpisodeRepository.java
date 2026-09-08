package com.uecesar.scramovie.repository;

import com.uecesar.scramovie.domain.SeriesEpisode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeriesEpisodeRepository extends JpaRepository<SeriesEpisode, Long> {
}
