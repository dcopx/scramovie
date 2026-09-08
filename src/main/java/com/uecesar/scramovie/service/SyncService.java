package com.uecesar.scramovie.service;

import com.uecesar.scramovie.domain.*;
import com.uecesar.scramovie.dto.MovieScrapingResult;
import com.uecesar.scramovie.dto.SeriesScrapingResult;
import com.uecesar.scramovie.infrastructure.MovieScraper;
import com.uecesar.scramovie.infrastructure.SeriesScraper;
import com.uecesar.scramovie.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SyncService {

    private final MovieRepository movieRepository;
    private final MovieVideoSourceRepository movieVideoSourceRepository;
    private final SeriesRepository seriesRepository;
    private final SeriesEpisodeRepository seriesEpisodeRepository;
    private final SeriesEpisodeVideoSourceRepository seriesEpisodeVideoSourceRepository;
    private final MovieScraper movieScraper;
    private final SeriesScraper seriesScraper;

    @Transactional
    public void syncMovie(String url, ScrapingConfig config) throws Exception {
        Optional<Movie> existing = movieRepository.findByUrl(url);
        
        if (existing.isPresent()) {
            Movie movie = existing.get();
            movieRepository.save(movie);
        } else {
            MovieScrapingResult result = movieScraper.scrapeMovie(url, config);
            Movie savedMovie = movieRepository.save(result.getMovie());
            
            for (MovieVideoSource source : result.getVideoSources()) {
                source.setMovie(savedMovie);
                movieVideoSourceRepository.save(source);
            }
        }
    }

    @Transactional
    public void syncSeries(String url, ScrapingConfig config) throws Exception {
        Optional<Series> existing = seriesRepository.findByUrl(url);
        
        Series series;
        if (existing.isPresent()) {
            series = existing.get();
            seriesRepository.save(series);
        } else {
            SeriesScrapingResult result = seriesScraper.scrapeSeries(url, config);
            series = seriesRepository.save(result.getSeries());
            
            for (SeriesEpisode episode : result.getEpisodes()) {
                SeriesEpisode savedEpisode = seriesEpisodeRepository.save(episode);
                
                List<SeriesEpisodeVideoSource> sources = result.getEpisodeVideoSources().get(episode);
                if (sources != null) {
                    for (SeriesEpisodeVideoSource source : sources) {
                        source.setEpisode(savedEpisode);
                        seriesEpisodeVideoSourceRepository.save(source);
                    }
                }
            }
        }
    }
}
