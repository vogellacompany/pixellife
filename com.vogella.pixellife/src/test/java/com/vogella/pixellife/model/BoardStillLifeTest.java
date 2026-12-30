package com.vogella.pixellife.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BoardStillLifeTest {

	@Test
	void shouldBeAStillLifeForABlock() {
		Board board = new Board(6, 6);
		board.toggle(2, 2);
		board.toggle(3, 2);
		board.toggle(2, 3);
		board.toggle(3, 3);
		assertTrue(board.isStillLife());
	}

	@Test
	void shouldNotBeAStillLifeForABlinker() {
		Board board = new Board(5, 5);
		board.toggle(1, 2);
		board.toggle(2, 2);
		board.toggle(3, 2);
		assertFalse(board.isStillLife());
	}
}
