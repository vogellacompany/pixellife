package com.vogella.pixellife.patterns;

import java.util.List;

import com.vogella.pixellife.model.Board;

/** A named pattern, each row uses 'O' for a living and '.' for a dead cell. */
public record Pattern(String name, List<String> rows) {

	public Pattern {
		rows = List.copyOf(rows);
	}

	public int width() {
		return rows.stream().mapToInt(String::length).max().orElse(0);
	}

	public int height() {
		return rows.size();
	}

	/** Sets the living cells of this pattern on the board, with its upper left corner at the given cell. */
	public void placeOn(Board board, int left, int top) {
		if (left < 0 || top < 0 || left + width() > board.getWidth() || top + height() > board.getHeight()) {
			throw new IllegalArgumentException("%s needs %d x %d cells and does not fit at (%d, %d) on a board of %d x %d cells"
					.formatted(name, width(), height(), left, top, board.getWidth(), board.getHeight()));
		}
		for (int y = 0; y < height(); y++) {
			String row = rows.get(y);
			for (int x = 0; x < row.length(); x++) {
				if (row.charAt(x) == 'O') {
					board.setAlive(left + x, top + y, true);
				}
			}
		}
	}
}
