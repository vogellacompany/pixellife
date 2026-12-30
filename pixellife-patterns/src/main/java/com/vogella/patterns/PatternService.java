package com.vogella.patterns;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class PatternService {

    private final Map<String, Pattern> patterns = new LinkedHashMap<>();

    public PatternService() {
        add(new Pattern("block", List.of("OO", "OO")));
        add(new Pattern("blinker", List.of("OOO")));
        add(new Pattern("glider", List.of(".O.", "..O", "OOO")));
    }

    public List<Pattern> all() {
        return List.copyOf(patterns.values());
    }

    public Optional<Pattern> find(String name) {
        return Optional.ofNullable(patterns.get(name.toLowerCase(Locale.ROOT)));
    }

    public Pattern add(Pattern pattern) {
        validate(pattern);
        String key = pattern.name().toLowerCase(Locale.ROOT);
        if (patterns.containsKey(key)) {
            throw new IllegalStateException("A pattern named " + pattern.name() + " already exists");
        }
        patterns.put(key, pattern);
        return pattern;
    }

    private static void validate(Pattern pattern) {
        if (pattern.name() == null || pattern.name().isBlank()) {
            throw new IllegalArgumentException("A pattern needs a name");
        }
        List<String> rows = pattern.rows();
        if (rows == null || rows.isEmpty()) {
            throw new IllegalArgumentException("A pattern needs at least one row");
        }
        int width = rows.get(0).length();
        for (String row : rows) {
            if (row.length() != width) {
                throw new IllegalArgumentException("All rows must have the same length");
            }
            if (!row.matches("[.O]+")) {
                throw new IllegalArgumentException("Rows may only contain . and O");
            }
        }
    }
}
