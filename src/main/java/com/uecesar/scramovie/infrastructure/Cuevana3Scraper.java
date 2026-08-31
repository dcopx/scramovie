package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.Movie;
import com.uecesar.scramovie.domain.Content;
import com.uecesar.scramovie.domain.Source;
import com.uecesar.scramovie.domain.ScraperType;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

@Service
public class Cuevana3iBioScraper implements MovieScraper {

    @Override
    public boolean supports(Source source) {
        return ScraperType.CUEVANA3_BIO.equals(source.getScraperType());
    }

    @Override
    public Content scrapeContent(String url, Source source) throws Exception {
        Document doc = Jsoup.connect(url)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .get();

        String title = doc.selectFirst("h1.title.page-title-hero").text();
        String description = doc.selectFirst(".backdrop-info > p").text();
        String thumbnail = doc.selectFirst(".backdrop-info figure img").attr("src");
        
        // Extraer servidor de video desde data-server
        String videoUrl = "";
        Elements serverElements = doc.select("ul.tabs-video li[data-server]");
        if (!serverElements.isEmpty()) {
            // Tomamos el primer servidor encontrado por defecto
            videoUrl = serverElements.first().attr("data-server");
        }

        return Movie.builder()
                .title(title)
                .description(description)
                .thumbnail(thumbnail)
                .videoUrl(videoUrl)
                .url(url)
                .build();
    }
}
