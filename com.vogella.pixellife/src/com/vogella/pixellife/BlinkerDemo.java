package com.vogella.pixellife;

import com.vogella.pixellife.model.Board;

public class BlinkerDemo {

	public static void main(String[] args) {
		Board board = new Board(8, 8);
		board.toggle(3, 4);
		board.toggle(4, 4);
		board.toggle(5, 4);
		System.out.println(board + " has " + board.aliveCells().size() + " living cells");
		for (int generation = 0; generation < 4; generation++) {
			System.out.println("Generation " + generation);
			System.out.println(board.render());
			board = board.next();
		}
	}
}
