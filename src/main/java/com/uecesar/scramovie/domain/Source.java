package com.uecesar.scramovie.domain;

import com.uecesar.scramovie.domain.type.ScraperType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "sources")
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Source {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String baseUrl;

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
    private String videoUrlSelector;
    private String thumbnailSelector;
    private String descriptionSelector;
    private String releaseYearSelector;
    private String genresSelector;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
