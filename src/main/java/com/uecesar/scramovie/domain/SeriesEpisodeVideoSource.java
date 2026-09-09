package com.uecesar.scramovie.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "series_episode_video_sources")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeriesEpisodeVideoSource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "episode_id", nullable = false)
    private SeriesEpisode episode;

    private String serverName;
    private String videoUrl;
    private String language;
    private String backDropPath;
}
