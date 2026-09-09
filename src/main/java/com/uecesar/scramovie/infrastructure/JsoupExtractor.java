package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.*;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import java.util.Collections;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public abstract class JsoupExtractor {

    protected String extractText(Document doc, String selector) {
        if (selector == null || selector.isEmpty()) return null;
        Element el = doc.select(selector).first();
        return el != null ? el.text() : null;
    }

    protected String extractAttr(Document doc, String selector, String attr) {
        if (selector == null || selector.isEmpty()) return null;
        Element el = doc.select(selector).first();
        return el != null ? el.attr(attr) : null;
    }

    protected Set<String> extractGenreNames(Document doc, String selector) {
        if (selector == null || selector.isEmpty()) return Collections.emptySet();
        
        Element container = doc.select(selector).first();
        if (container == null) return Collections.emptySet();
        
        return container.select("a").stream()
                .map(Element::text)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toSet());
    }

    protected Set<Genre> extractGenres(Document doc, String selector) {
        if (selector == null || selector.isEmpty()) return Collections.emptySet();
        
        Element container = doc.select(selector).first();
        if (container == null) return Collections.emptySet();
        
        return container.select("a").stream()
                .map(Element::text)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(name -> Genre.builder().name(name).build())
                .collect(Collectors.toSet());
    }

    protected String extractTitle(Document doc, String selector) {
        Element el = doc.select(selector).first();
        return el != null ? el.ownText().trim() : null;
    }

    protected Double extractRating(Document doc, String selector) {
        Element el = doc.select(selector).first();
        if (el == null) return null;
        String ratingText = el.select("span.voteav").text();
        try {
            return !ratingText.isEmpty() ? Double.parseDouble(ratingText) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    protected Integer extractYear(Document doc, String selector) {
        Element container = doc.select(selector).first();
        if (container == null) return null;

        // Intentar extraer de texto directo o de un párrafo hijo
        String text = container.select("p").isEmpty() ? container.text() : container.select("p").text();
        
        Pattern yearPattern = Pattern.compile("\\b\\d{4}\\b");
        Matcher matcher = yearPattern.matcher(text);
        if (matcher.find()) {
            try {
                return Integer.parseInt(matcher.group());
            } catch (NumberFormatException e) {
                // ignore
            }
        }
        return null;
    }

}
