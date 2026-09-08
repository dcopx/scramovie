package com.uecesar.scramovie.dto;

import com.uecesar.scramovie.domain.Series;
import com.uecesar.scramovie.domain.SeriesEpisode;
import com.uecesar.scramovie.domain.SeriesEpisodeVideoSource;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class SeriesScrapingResult {
    private Series series;
    private List<SeriesEpisode> episodes;
    private Map<SeriesEpisode, List<SeriesEpisodeVideoSource>> episodeVideoSources;
}
