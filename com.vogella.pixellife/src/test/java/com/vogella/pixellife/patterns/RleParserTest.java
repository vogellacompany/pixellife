package com.vogella.pixellife.patterns;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RleParserTest {

	private static final String GUN = """
			#N Gosper glider gun
			#O Bill Gosper
			x = 36, y = 9, rule = B3/S23
			24bo$22bobo$12b2o6b2o12b2o$11bo3bo4b2o12b2o$2o8bo5bo3b2o$2o8bo3bob2o4b
			obo$10bo5bo7bo$11bo3bo$12b2o!
			""";

	@ParameterizedTest(name = "{0}x{1} {2}")
	@CsvSource({
			"3, 3, bob$2bo$3o!, .O./..O/OOO",
			"3, 1, 3o!, OOO",
			"2, 2, 2o$2o!, OO/OO",
			"3, 3, o2$2bo!, O../.../..O",
			"3, 1, o!, O..",
			"3, 3, 3o!, OOO/.../...",
			"12, 1, 10bo!, ..........O.",
			"2, 2, 2o$2o$!, OO/OO" })
	void shouldParseTheRows(int width, int height, String data, String expectedRows) {
		Pattern pattern = RleParser.parse("x = " + width + ", y = " + height + "\n" + data);
		assertEquals(List.of(expectedRows.split("/")), pattern.rows());
	}

	@Test
	void shouldReadTheName() {
		assertEquals("Gosper glider gun", RleParser.parse(GUN).name());
	}

	@Test
	void shouldParseTheGunOfThePatternLibrary() {
		assertEquals(PatternLibrary.GOSPER_GLIDER_GUN.rows(), RleParser.parse(GUN).rows());
	}

	@Test
	void shouldIgnoreWhitespaceInTheDataAndTextAfterTheEnd() {
		assertEquals(List.of("OOO", "..."), RleParser.parse("x=3,y=2\r\n 3\r\n o !\r\nxyz").rows());
	}

	@Test
	void shouldRejectAnotherRule() {
		assertError("x = 3, y = 3, rule = B36/S23\nbob$2bo$3o!", "B36/S23");
	}

	@Test
	void shouldRejectAMissingHeader() {
		assertError("#N Glider\nbob$2bo$3o!", "header");
	}

	@Test
	void shouldRejectAMissingEnd() {
		assertError("x = 3, y = 3\nbob$2bo$3o", "'!'");
	}

	@Test
	void shouldRejectAnUnknownSymbol() {
		assertError("x = 3, y = 1\nbxb!", "'x'");
	}

	@Test
	void shouldRejectARowWhichIsTooWide() {
		assertError("x = 3, y = 1\n4o!", "width");
	}

	@Test
	void shouldRejectTooManyRows() {
		assertError("x = 3, y = 1\n3o$o!", "height");
	}

	@Test
	void shouldRejectAHugeNumber() {
		assertError("x = 3, y = 1\n99999999999o!", "number");
	}

	private static void assertError(String text, String expectedInMessage) {
		String message = assertThrows(IllegalArgumentException.class, () -> RleParser.parse(text)).getMessage();
		assertTrue(message.contains(expectedInMessage), message);
	}
}
