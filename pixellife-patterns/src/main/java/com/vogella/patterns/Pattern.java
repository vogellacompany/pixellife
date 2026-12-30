package com.vogella.patterns;

import java.util.List;

/** A named Game of Life pattern, each row uses O for a living and . for a dead cell. */
public record Pattern(String name, List<String> rows) {
}
