package com.vogella.pixellife.patterns;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.vogella.pixellife.model.Board;

class PatternTest {

	private static Board boardWith(Pattern pattern, int width, int height, int left, int top) {
		Board board = new Board(width, height);
		pattern.placeOn(board, left, top);
		return board;
	}

	private static Board after(int generations, Board board) {
		for (int i = 0; i < generations; i++) {
			board = board.next();
		}
		return board;
	}

	@Test
	void blockDoesNotChange() {
		Board block = boardWith(PatternLibrary.BLOCK, 6, 6, 2, 2);
		assertEquals(4, block.aliveCells().size());
		assertEquals(block, block.next());
	}

	@Test
	void blinkerHasPeriodTwo() {
		Board blinker = boardWith(PatternLibrary.BLINKER, 5, 5, 1, 2);
		Board vertical = boardWith(new Pattern("Vertical blinker", List.of("O", "O", "O")), 5, 5, 2, 1);
		assertEquals(vertical, blinker.next());
		assertEquals(blinker, after(2, blinker));
	}

	@Test
	void gliderMovesOneCellDiagonallyInFourGenerations() {
		Board glider = boardWith(PatternLibrary.GLIDER, 20, 20, 5, 5);
		Board moved = boardWith(PatternLibrary.GLIDER, 20, 20, 6, 6);
		assertEquals(moved, after(4, glider));
	}

	@Test
	void gosperGliderGunHas36LivingCells() {
		Board gun = boardWith(PatternLibrary.GOSPER_GLIDER_GUN, 60, 40, 2, 2);
		assertEquals(36, gun.aliveCells().size());
	}

	@Test
	void gosperGliderGunGrowsByOneGliderIn30Generations() {
		Board gun = boardWith(PatternLibrary.GOSPER_GLIDER_GUN, 80, 60, 2, 2);
		assertEquals(41, after(30, gun).aliveCells().size());
		assertEquals(46, after(60, gun).aliveCells().size());
	}

	@Test
	void placeOnRejectsAPatternWhichDoesNotFit() {
		Board board = new Board(5, 5);
		assertThrows(IllegalArgumentException.class, () -> PatternLibrary.GLIDER.placeOn(board, 3, 0));
		assertThrows(IllegalArgumentException.class, () -> PatternLibrary.GLIDER.placeOn(board, 0, 3));
		assertThrows(IllegalArgumentException.class, () -> PatternLibrary.GLIDER.placeOn(board, -1, 0));
		assertThrows(IllegalArgumentException.class, () -> PatternLibrary.GLIDER.placeOn(board, 0, -1));
		assertEquals(new Board(5, 5), board);
	}

	@Test
	void shouldReturnTheToadToItsStartAfterTwoGenerations() {
		Board toad = boardWith(PatternLibrary.TOAD, 6, 6, 1, 2);
		assertNotEquals(toad, toad.next());
		assertEquals(toad, after(2, toad));
	}

	@Test
	void shouldKeepAGliderAliveOnANonSquareBoard() {
		Board board = new Board(20, 30);
		PatternLibrary.GLIDER.placeOn(board, 5, 5);
		for (int i = 0; i < 120; i++) {
			board = board.next();
		}
		int living = 0;
		for (int x = 0; x < board.getWidth(); x++) {
			for (int y = 0; y < board.getHeight(); y++) {
				if (board.isAlive(x, y)) {
					living++;
				}
			}
		}
		assertEquals(5, living);
		assertTrue(board.isAlive(16, 5));
	}
}
