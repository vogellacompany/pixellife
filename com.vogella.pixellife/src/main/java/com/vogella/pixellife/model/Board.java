package com.vogella.pixellife.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Board {

	private final int width;
	private final int height;
	private final boolean[][] cells;
	private final int[][] ages;

	public Board(int width, int height) {
		this.width = width;
		this.height = height;
		this.cells = new boolean[height][width];
		this.ages = new int[height][width];
	}

	public Board(int width, int height, boolean[][] cells) {
		this.width = width;
		this.height = height;
		this.cells = cells;
		this.ages = new int[height][width];
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				ages[y][x] = cells[y][x] ? 1 : 0;
			}
		}
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	public boolean isAlive(int x, int y) {
		return cells[y][x];
	}

	public void toggle(int x, int y) {
		setAlive(x, y, !cells[y][x]);
	}

	/** Returns the share of living cells, between 0.0 and 1.0. */
	public double density() {
		return (double) countLiving() / (width * height);
	}

	/** Returns whether the next generation equals the current one. */
	public boolean isStillLife() {
		return equals(next());
	}

	public boolean isEmpty() {
		return countLiving() == 0;
	}

	public int countLiving() {
		int count = 0;
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				if (cells[y][x]) {
					count++;
				}
			}
		}
		return count;
	}

	public List<int[]> aliveCells() {
		List<int[]> result = new ArrayList<>();
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				if (cells[y][x]) {
					result.add(new int[] { x, y });
				}
			}
		}
		return result;
	}

	public void setAlive(int x, int y, boolean alive) {
		if (cells[y][x] != alive) {
			cells[y][x] = alive;
			ages[y][x] = alive ? 1 : 0;
		}
	}

	/** Returns 1 for a cell which was just born, plus one for every generation it survived, and 0 for a dead cell. */
	public int getAge(int x, int y) {
		return ages[y][x];
	}

	public Board next() {
		Board result = new Board(width, height);
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				int neighbors = countNeighbors(y, x);
				boolean alive = isAlive(x, y);
				if (Rules.nextState(alive, neighbors)) {
					result.cells[y][x] = true;
					result.ages[y][x] = ages[y][x] + 1;
				}
			}
		}
		return result;
	}

	private int countNeighbors(int y, int x) {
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
		return n;
	}

	private static int wrap(int value, int size) {
		if (value < 0) {
			return size - 1;
		}
		if (value >= size) {
			return 0;
		}
		return value;
	}

	/** Returns the board as text with one line per row. Living cells are '#', dead cells are '.'. */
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

	// equals and hashCode ignore the ages, so an oscillator equals its start state after one period
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.deepHashCode(cells);
		result = prime * result + Objects.hash(height, width);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Board other = (Board) obj;
		return Arrays.deepEquals(cells, other.cells) && height == other.height && width == other.width;
	}

	@Override
	public String toString() {
		return "Board [width=" + width + ", height=" + height + "]";
	}
}
