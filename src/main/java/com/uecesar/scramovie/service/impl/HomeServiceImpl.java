package com.uecesar.scramovie.service.impl;

import com.uecesar.scramovie.domain.Source;
import com.uecesar.scramovie.dto.content.HomeContentDTO;
import com.uecesar.scramovie.infrastructure.MovieScraper;
import com.uecesar.scramovie.mapper.HomeContentMapper;
import com.uecesar.scramovie.repository.HomeRepository;
import com.uecesar.scramovie.repository.SourceRepository;
import com.uecesar.scramovie.service.HomeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class HomeServiceImpl implements HomeService {

    private final HomeRepository homeRepository;
    private final HomeContentMapper homeContentMapper;
    private final SourceRepository sourceRepository;
    private final List<MovieScraper> scrapers;

    public List<HomeContentDTO> getHomeList() {
        List<HomeContentDTO> allSummaries = new ArrayList<>();
        List<Source> activeSources = sourceRepository.findAll().stream()
                .filter(Source::isActive)
                .toList();

        for (Source source : activeSources) {
            var scraper = scrapers.stream()
                    .filter(s -> s.supports(source))
                    .findFirst()
                    .orElse(null);
            
            if (scraper != null) {
                try {
                    allSummaries.addAll(scraper.scrapeList(source));
                } catch (UnsupportedOperationException e) {
                    log.error("Source {} does not support listing", source.getName(), e);
                } catch (Exception e) {
                    log.error("Error scraping source: {}", source.getName(), e);
                }
            }
        }
        return allSummaries;
    }

    @Override
    public List<HomeContentDTO> search(String search, Pageable pageable) {
        return homeRepository
                .findByTitleContainingIgnoreCase(search, pageable)
                .map(homeContentMapper::toDTO)
                .toList();
    }

    @Override
    public List<HomeContentDTO> getPopular(Pageable pageable) {
        return homeRepository
                .findAllByOrderByViewsDesc(pageable)
                .map(homeContentMapper::toDTO)
                .toList();
    }

    @Override
    public List<HomeContentDTO> getRecent(Pageable pageable) {
        return homeRepository
                .findAllByOrderByUpdatedAtDesc(pageable)
                .map(homeContentMapper::toDTO)
                .toList();
    }
}
