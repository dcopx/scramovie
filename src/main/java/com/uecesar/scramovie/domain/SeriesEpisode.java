package com.uecesar.scramovie.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "series_episodes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeriesEpisode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "series_id", nullable = false)
    private Series series;

    private Integer seasonNumber;
    private Integer episodeNumber;
    private String title;
    private String thumbnail;
    
    @Column(nullable = false)
    private String url;
    
    private String videoUrl;
}
