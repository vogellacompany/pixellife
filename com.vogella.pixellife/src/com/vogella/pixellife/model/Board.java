package com.vogella.pixellife.model;

public class Board {

	private final int width;
	private final int height;
	private final boolean[][] cells;

	public Board(int width, int height) {
		this.width = width;
		this.height = height;
		this.cells = new boolean[height][width];
	}

	public boolean isAlive(int x, int y) {
		return cells[y][x];
	}

	public void toggle(int x, int y) {
		cells[y][x] = !cells[y][x];
	}

	public void setAlive(int x, int y, boolean alive) {
		cells[y][x] = alive;
	}

	public Board next() {
		Board result = new Board(width, height);
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				int n = 0;
				for (int dy = -1; dy <= 1; dy++) {
					for (int dx = -1; dx <= 1; dx++) {
						if (dx == 0 && dy == 0) {
							continue;
						}
						if (isAlive(wrap(x + dx, width), wrap(y + dy, height))) {
							n++;
						}
					}
				}
				boolean alive = isAlive(x, y);
				result.cells[y][x] = alive ? (n == 2 || n == 3) : n == 3;
			}
		}
		return result;
	}

	private static int wrap(int value, int size) {
		if (value < 0) {
			return size - 1;
		}
		if (value >= size - 1) {
			return 0;
		}
		return value;
	}

	public String render() {
		StringBuilder sb = new StringBuilder();
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				sb.append(cells[y][x] ? '#' : '.');
			}
			sb.append('\n');
		}
		return sb.toString();
	}
}
