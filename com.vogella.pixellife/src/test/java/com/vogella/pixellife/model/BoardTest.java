package com.vogella.pixellife.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BoardTest {

	private static Board boardWith(int width, int height, int... xy) {
		Board board = new Board(width, height);
		for (int i = 0; i < xy.length; i += 2) {
			board.toggle(xy[i], xy[i + 1]);
		}
		return board;
	}

	@Test
	void blinkerOscillatesWithPeriodTwo() {
		Board horizontal = boardWith(8, 8, 3, 4, 4, 4, 5, 4);
		Board vertical = boardWith(8, 8, 4, 3, 4, 4, 4, 5);
		assertEquals(vertical, horizontal.next());
		assertEquals(horizontal, horizontal.next().next());
	}

	@Test
	void blockDoesNotChange() {
		Board block = boardWith(8, 8, 3, 3, 4, 3, 3, 4, 4, 4);
		assertEquals(block, block.next());
	}

	@Test
	void gliderMovesOneCellDiagonallyInFourGenerations() {
		Board glider = boardWith(8, 8, 2, 1, 3, 2, 1, 3, 2, 3, 3, 3);
		Board moved = boardWith(8, 8, 3, 2, 4, 3, 2, 4, 3, 4, 4, 4);
		Board board = glider;
		for (int i = 0; i < 4; i++) {
			board = board.next();
		}
		assertEquals(moved, board);
	}

	@Test
	void gliderWrapsAroundTheEdge() {
		Board glider = boardWith(6, 6, 2, 1, 3, 2, 1, 3, 2, 3, 3, 3);
		Board board = glider;
		// six cells diagonally on a 6x6 board take 24 generations to come home
		for (int i = 0; i < 24; i++) {
			board = board.next();
		}
		assertEquals(glider, board);
	}

	@Test
	void beehiveDoesNotChange() {
		Board beehive = boardWith(8, 8, 3, 2, 4, 2, 2, 3, 5, 3, 3, 4, 4, 4);
		assertEquals(beehive, beehive.next());
	}
}
