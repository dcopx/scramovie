package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.Movie;
import com.uecesar.scramovie.domain.Content;
import com.uecesar.scramovie.domain.Source;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class Cuevana3iBioScraper implements MovieScraper {

    @Override
    public boolean supports(Source source) {
        return source.getBaseUrl().contains("cuevana3i.bio");
    }

    @Override
    public Content scrapeContent(String url, Source source) throws Exception {
        Document doc = Jsoup.connect(url)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .get();

        String title = doc.title();
        String videoUrl = "";
        String thumbnail = "";

        // Try to find video URL from iframes, prioritizing absolute URLs
        Elements iframes = doc.select("iframe");
        for (Element iframe : iframes) {
            String src = iframe.attr("abs:src"); // Get absolute URL
            if (src != null && !src.isEmpty()) {
                videoUrl = src;
                break;
            }
            String dataSrc = iframe.attr("abs:data-src"); // Get absolute URL
            if (dataSrc != null && !dataSrc.isEmpty()) {
                videoUrl = dataSrc;
                break;
            }
        }

        // If videoUrl is still empty, try to find it in script tags
        if (videoUrl.isEmpty()) {
            Elements scriptElements = doc.select("script");
            Pattern videoPattern = Pattern.compile("(https?://[^\\s\"']+\\.(mp4|m3u8|webm|avi|mov|flv|wmv|mkv)[^\\s\"']*)"); // Regex to find common video file URLs
            Pattern playerSrcPattern = Pattern.compile("player\\.src\\(['\"](https?://[^\\s\"']+)['\"]\\)"); // Regex for player.src('url')
            Pattern videoJsSrcPattern = Pattern.compile("src: ['\"](https?://[^\\s\"']+)['\"]"); // Regex for video.js like src: 'url'

            for (Element script : scriptElements) {
                String scriptContent = script.html();

                Matcher matcher = videoPattern.matcher(scriptContent);
                if (matcher.find()) {
                    videoUrl = matcher.group(1);
                    break;
                }

                matcher = playerSrcPattern.matcher(scriptContent);
                if (matcher.find()) {
                    videoUrl = matcher.group(1);
                    break;
                }

                matcher = videoJsSrcPattern.matcher(scriptContent);
                if (matcher.find()) {
                    videoUrl = matcher.group(1);
                    break;
                }
            }
        }


        // Try to get thumbnail from og:image meta tag
        Element ogImage = doc.select("meta[property=og:image]").first();
        if (ogImage != null) {
            thumbnail = ogImage.attr("content");
        } else {
            // Fallback: try to find an img tag that looks like a poster
            Element posterImg = doc.select("img[src*=/poster/]").first(); // Common pattern for poster images
            if (posterImg == null) {
                posterImg = doc.select("img[class*=poster]").first(); // Common class for poster images
            }
            if (posterImg == null) {
                posterImg = doc.select("img[alt*=poster]").first(); // Common alt text for poster images
            }
            if (posterImg != null) {
                thumbnail = posterImg.attr("src");
            }
        }

        return Movie.builder()
                .title(title)
                .videoUrl(videoUrl)
                .thumbnail(thumbnail)
                .build();
    }
}