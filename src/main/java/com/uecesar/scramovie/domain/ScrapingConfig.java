package com.uecesar.scramovie.domain;

import com.uecesar.scramovie.domain.type.ScraperType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "scraping_config")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScrapingConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String baseUrl;
    private String startUrl;
    @Builder.Default
    private boolean active = true;

    @Enumerated(EnumType.STRING)
    private ScraperType scraperType;
    
    private String movieUrlPattern;
    private String paginationSelector;
    private String linkExtractorSelector;
    private String contentUrlPattern;
    private String listItemSelector;
    private String listTitleSelector;
    private String listPosterSelector;
    private String listUrlSelector;
    private String listRatingSelector;

    private String titleSelector;
    @Column(name = "video_url_selector_cfg")
    private String videoUrlSelector;
    @Column(name = "thumbnail_selector_cfg")
    private String thumbnailSelector;
    @Column(name = "description_selector_cfg")
    private String descriptionSelector;
    @Column(name = "release_year_selector_cfg")
    private String releaseYearSelector;
    @Column(name = "genres_selector_cfg")
    private String genresSelector;
    private String seasonListSelector;
    @Column(name = "backdrop_path_selector_cfg")
    private String backdropPathSelector;
}
