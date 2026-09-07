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

    protected Integer extractYear(Document doc, String selector) {
        String releaseYearStr = extractText(doc, selector);
        if (releaseYearStr == null) return null;
        
        Pattern yearPattern = Pattern.compile("\\b\\d{4}\\b");
        Matcher matcher = yearPattern.matcher(releaseYearStr);
        String foundYear = null;
        while (matcher.find()) {
            foundYear = matcher.group();
        }
        return foundYear != null ? Integer.parseInt(foundYear) : null;
    }
}
