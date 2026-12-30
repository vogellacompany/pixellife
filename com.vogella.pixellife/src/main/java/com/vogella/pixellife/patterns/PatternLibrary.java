package com.vogella.pixellife.patterns;

import java.util.List;

/** The patterns of the Patterns menu. */
public final class PatternLibrary {

	public static final Pattern BLOCK = new Pattern("Block", List.of(
			"OO",
			"OO"));

	public static final Pattern BLINKER = new Pattern("Blinker", List.of(
			"OOO"));

	public static final Pattern TOAD = new Pattern("Toad", List.of(
			".OOO",
			"OOO."));

	public static final Pattern GLIDER = new Pattern("Glider", List.of(
			".O.",
			"..O",
			"OOO"));

	public static final Pattern GOSPER_GLIDER_GUN = new Pattern("Gosper glider gun", List.of(
			"........................O...........",
			"......................O.O...........",
			"............OO......OO............OO",
			"...........O...O....OO............OO",
			"OO........O.....O...OO..............",
			"OO........O...O.OO....O.O...........",
			"..........O.....O.......O...........",
			"...........O...O....................",
			"............OO......................"));

	private PatternLibrary() {
	}

	public static List<Pattern> all() {
		return List.of(BLOCK, BLINKER, TOAD, GLIDER, GOSPER_GLIDER_GUN);
	}
}
