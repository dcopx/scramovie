USE DBSCRAP
GO

-- 1. Tabla de Configuración de Scraping (Tabla independiente)
CREATE TABLE scraping_config (
                                 id BIGINT IDENTITY(1,1) PRIMARY KEY,
                                 name NVARCHAR(255),
                                 base_url NVARCHAR(255),
                                 start_url NVARCHAR(255),
                                 active BIT DEFAULT 1,
                                 scraper_type NVARCHAR(50),
                                 movie_url_pattern NVARCHAR(255),
                                 pagination_selector NVARCHAR(255),
                                 link_extractor_selector NVARCHAR(255),
                                 content_url_pattern NVARCHAR(255),
                                 list_item_selector NVARCHAR(255),
                                 list_title_selector NVARCHAR(255),
                                 list_poster_selector NVARCHAR(255),
                                 list_url_selector NVARCHAR(255),
                                 list_rating_selector NVARCHAR(255),
                                 title_selector NVARCHAR(255),
                                 video_url_selector_cfg NVARCHAR(255),
                                 thumbnail_selector_cfg NVARCHAR(255),
                                 description_selector_cfg NVARCHAR(255),
                                 release_year_selector_cfg NVARCHAR(255),
                                 genres_selector_cfg NVARCHAR(255),
                                 season_list_selector NVARCHAR(255),
                                 backdrop_path_selector_cfg NVARCHAR(255)
)
GO

-- 2. Tabla de Usuarios
CREATE TABLE users (
                       id BIGINT IDENTITY(1,1) PRIMARY KEY,
                       username NVARCHAR(255) NOT NULL UNIQUE,
                       password NVARCHAR(255) NOT NULL
)
GO

-- 3. Tabla de Géneros
CREATE TABLE genres (
                        id BIGINT IDENTITY(1,1) PRIMARY KEY,
                        name NVARCHAR(255) NOT NULL UNIQUE
)
GO

-- 4. Tabla de Películas (Con FK a scraping_config)
CREATE TABLE movies (
                        id BIGINT IDENTITY(1,1) PRIMARY KEY,
                        title NVARCHAR(255) NOT NULL,
                        description NVARCHAR(MAX),
                        poster NVARCHAR(255),
                        release_year INT,
                        url NVARCHAR(500) NOT NULL UNIQUE,
                        duration INT,
                        rating FLOAT,
                        created_at DATETIME2,
                        updated_at DATETIME2,
                        scraping_config_id BIGINT,
                        CONSTRAINT FK_Movie_ScrapingConfig FOREIGN KEY (scraping_config_id) REFERENCES scraping_config(id)
)
GO

-- 5. Tabla de Series (Con FK a scraping_config)
CREATE TABLE series (
                        id BIGINT IDENTITY(1,1) PRIMARY KEY,
                        title NVARCHAR(255) NOT NULL,
                        description NVARCHAR(MAX),
                        poster NVARCHAR(255),
                        release_year INT,
                        url NVARCHAR(500) NOT NULL UNIQUE,
                        created_at DATETIME2,
                        updated_at DATETIME2,
                        scraping_config_id BIGINT,
                        CONSTRAINT FK_Series_ScrapingConfig FOREIGN KEY (scraping_config_id) REFERENCES scraping_config(id)
)
GO

-- 6. Tabla de Episodios
CREATE TABLE series_episodes (
                                 id BIGINT IDENTITY(1,1) PRIMARY KEY,
                                 series_id BIGINT NOT NULL,
                                 season_number INT NOT NULL,
                                 episode_number INT NOT NULL,
                                 title NVARCHAR(255),
                                 back_drop_path NVARCHAR(255),
                                 url NVARCHAR(500) NOT NULL,
                                 CONSTRAINT FK_Episode_Series FOREIGN KEY (series_id) REFERENCES series(id)
)
GO

-- 7. Tablas intermedias de géneros
CREATE TABLE movie_genres (
                              movie_id BIGINT NOT NULL,
                              genre_id BIGINT NOT NULL,
                              PRIMARY KEY (movie_id, genre_id),
                              CONSTRAINT FK_MG_Movie FOREIGN KEY (movie_id) REFERENCES movies(id),
                              CONSTRAINT FK_MG_Genre FOREIGN KEY (genre_id) REFERENCES genres(id)
)
GO

CREATE TABLE series_genres (
                               series_id BIGINT NOT NULL,
                               genre_id BIGINT NOT NULL,
                               PRIMARY KEY (series_id, genre_id),
                               CONSTRAINT FK_SG_Series FOREIGN KEY (series_id) REFERENCES series(id),
                               CONSTRAINT FK_SG_Genre FOREIGN KEY (genre_id) REFERENCES genres(id)
)
GO

-- 8. Nueva tabla para servidores de video
CREATE TABLE movie_video_sources (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    movie_id BIGINT NOT NULL,
    server_name NVARCHAR(255),
    back_drop_path NVARCHAR(255),
    language NVARCHAR(255),
    video_url NVARCHAR(500),
    CONSTRAINT FK_MovieVideoSource_Movie FOREIGN KEY (movie_id) REFERENCES movies(id)
)
GO

-- 9. Nueva tabla para servidores de video de episodios
CREATE TABLE series_episode_video_sources (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    episode_id BIGINT NOT NULL,
    server_name NVARCHAR(255),
    back_drop_path NVARCHAR(255),
    language NVARCHAR(255),
    video_url NVARCHAR(500),
    CONSTRAINT FK_SeriesEpisodeVideoSource_Episode FOREIGN KEY (episode_id) REFERENCES series_episodes(id)
)
GO
