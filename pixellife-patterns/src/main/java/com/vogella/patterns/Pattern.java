package com.vogella.patterns;

import java.util.List;
import java.util.stream.IntStream;

/** A named Game of Life pattern, each row uses O for a living and . for a dead cell. */
public record Pattern(String name, List<String> rows) {

    /** Returns this pattern rotated by 90 degrees clockwise. */
    public Pattern rotated() {
        return new Pattern(name, IntStream.range(0, rows.getFirst().length()).mapToObj(this::columnFromBottom).toList());
    }

    private String columnFromBottom(int column) {
        StringBuilder result = new StringBuilder();
        for (String row : rows.reversed()) {
            result.append(row.charAt(column));
        }
        return result.toString();
    }
}
