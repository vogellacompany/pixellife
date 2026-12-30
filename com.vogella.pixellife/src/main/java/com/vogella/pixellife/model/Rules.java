package com.vogella.pixellife.model;

public class Rules {

	static boolean nextState(boolean alive, int neighbors) {
		return switch (neighbors) {
			case 3 -> true;
			case 2 -> alive;
			default -> false;
		};
	}
}
