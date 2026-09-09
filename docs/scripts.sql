USE DBSCRAP
GO

INSERT INTO users (username, password)
VALUES ('admin', '$2a$10$evuoB0MBzRl2Uy0AsCZOgulOuvDE7Z6g0HwpcdjTC10F55FUrVJPa');
GO

-- Inserción de configuración de scraping para Peliculas (Cuevana3)
INSERT INTO scraping_config (
    name, base_url, start_url, scraper_type,
    link_extractor_selector, pagination_selector, content_url_pattern,
    title_selector, video_url_selector_cfg, thumbnail_selector_cfg,
    description_selector_cfg, release_year_selector_cfg, genres_selector_cfg,
    backdrop_path_selector_cfg
)
VALUES (
           'Cuevana3', 'https://cuevana3l.biz', 'https://cuevana3l.biz/peliculas', 'MOVIE',
           '.movie-item > a', 'ul.pagination li > a[rel="next"]', '.*\/pelicula\/.*',
           '.page-title-hero', '#player .tabs-video > .tab-video-item', '.backdrop-info img',
           '.backdrop-info > p', 'div.section:has(h2:contains(Año de estreno)) p', 'a.jump-link',
        '.backdrop .backdrop-image img'
       );
GO

-- Inserción de configuración de scraping para Series (Cuevana3)
INSERT INTO scraping_config (
    name, base_url, start_url, scraper_type,
    link_extractor_selector, pagination_selector, content_url_pattern,
    title_selector, video_url_selector_cfg, thumbnail_selector_cfg,
    description_selector_cfg, release_year_selector_cfg, genres_selector_cfg,
    season_list_selector, backdrop_path_selector_cfg
)
VALUES (
           'Cuevana3 Series', 'https://cuevana3l.biz', 'https://cuevana3l.biz/series', 'SERIES',
           '.movie-item > a', 'ul.pagination li > a[rel="next"]', '.*\/serie\/.*',
           '.title-detail-hero-content h1.title', '#player .tabs-video > .tab-video-item', '.poster img',
           '.title-detail .section:nth-of-type(2) > p', 'div.section:has(h2:contains(Año de estreno)) p', 'a.jump-link',
           '.objects-lists .objects-item > a', '.backdrop .backdrop-image img'
       );
GO