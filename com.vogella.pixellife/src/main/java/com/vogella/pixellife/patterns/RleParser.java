package com.vogella.pixellife.patterns;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;

/** Reads patterns in the run-length encoded format of the LifeWiki. */
public final class RleParser {

	private static final java.util.regex.Pattern HEADER = java.util.regex.Pattern
			.compile("x\\s*=\\s*(\\d{1,4})\\s*,\\s*y\\s*=\\s*(\\d{1,4})\\s*(?:,\\s*rule\\s*=\\s*(\\S+)\\s*)?");
	private static final String RULE = "B3/S23";
	private static final int MAX_COUNT = 9999;

	private RleParser() {
	}

	/** Returns the pattern of the text, or throws an IllegalArgumentException which says what is wrong. */
	public static Pattern parse(String text) {
		String name = "Unnamed pattern";
		Matcher header = null;
		StringBuilder data = new StringBuilder();
		for (String line : text.lines().map(String::strip).toList()) {
			if (line.startsWith("#")) {
				if (line.startsWith("#N ")) {
					name = line.substring(3).strip();
				}
			} else if (header != null) {
				data.append(line);
			} else if (!line.isEmpty()) {
				header = HEADER.matcher(line);
				if (!header.matches()) {
					throw new IllegalArgumentException("The header line 'x = <width>, y = <height>' is missing");
				}
			}
		}
		if (header == null) {
			throw new IllegalArgumentException("The header line 'x = <width>, y = <height>' is missing");
		}
		String rule = header.group(3);
		if (rule != null && !rule.equalsIgnoreCase(RULE)) {
			throw new IllegalArgumentException("The rule " + rule + " is not supported, only " + RULE);
		}
		return new Pattern(name,
				parseRows(data, Integer.parseInt(header.group(1)), Integer.parseInt(header.group(2))));
	}

	private static List<String> parseRows(CharSequence data, int width, int height) {
		List<String> rows = new ArrayList<>();
		StringBuilder row = new StringBuilder();
		int count = 0;
		for (int i = 0; i < data.length(); i++) {
			char symbol = data.charAt(i);
			if (Character.isWhitespace(symbol)) {
				continue;
			}
			if (symbol >= '0' && symbol <= '9') {
				count = count * 10 + symbol - '0';
				if (count > MAX_COUNT) {
					throw new IllegalArgumentException("A number in the data is larger than " + MAX_COUNT);
				}
				continue;
			}
			int repeat = Math.max(count, 1);
			count = 0;
			switch (symbol) {
			case 'b' -> append(row, ".", repeat, width);
			case 'o' -> append(row, "O", repeat, width);
			case '$' -> {
				for (int r = 0; r < repeat; r++) {
					addRow(rows, row, width, height);
				}
			}
			case '!' -> {
				if (!row.isEmpty()) {
					addRow(rows, row, width, height);
				}
				while (rows.size() < height) {
					addRow(rows, row, width, height);
				}
				return rows;
			}
			default -> throw new IllegalArgumentException("Unknown symbol '" + symbol + "' in the data");
			}
		}
		throw new IllegalArgumentException("The '!' at the end of the data is missing");
	}

	private static void append(StringBuilder row, String cell, int repeat, int width) {
		if (row.length() + repeat > width) {
			throw new IllegalArgumentException("A row is longer than the width " + width + " of the header");
		}
		row.repeat(cell, repeat);
	}

	/** Pads the row with dead cells, adds it and clears it for the next one. */
	private static void addRow(List<String> rows, StringBuilder row, int width, int height) {
		if (rows.size() == height) {
			throw new IllegalArgumentException("The data has more rows than the height " + height + " of the header");
		}
		row.repeat(".", width - row.length());
		rows.add(row.toString());
		row.setLength(0);
	}
}
