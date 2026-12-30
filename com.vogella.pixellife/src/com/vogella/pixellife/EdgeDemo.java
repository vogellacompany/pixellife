package com.vogella.pixellife;

import com.vogella.pixellife.model.Board;

public class EdgeDemo {

	public static void main(String[] args) {
		Board board = new Board(6, 6);
		board.toggle(2, 1);
		board.toggle(3, 2);
		board.toggle(1, 3);
		board.toggle(2, 3);
		board.toggle(3, 3);
		for (int generation = 1; generation <= 24; generation++) {
			board = board.next();
			if (generation % 4 == 0) {
				System.out.println("Generation " + generation);
				System.out.println(board.render());
			}
		}
	}
}
