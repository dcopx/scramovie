package com.uecesar.scramovie.repository;

import com.uecesar.scramovie.domain.MovieVideoSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieVideoSourceRepository extends JpaRepository<MovieVideoSource, Long> {
    List<MovieVideoSource> findByMovieId(Long movieId);
}
