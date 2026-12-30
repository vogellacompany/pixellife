package org.eclipse.example.calc.internal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.eclipse.example.calc.Operations;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculatorTest {

	private static class Display implements TextProvider {

		private String text = "0";

		@Override
		public void setDisplayText(String text) {
			this.text = text;
		}

		@Override
		public String getDisplayText() {
			return text;
		}
	}

	private final Display display = new Display();
	private Calculator calculator;

	@BeforeEach
	void createCalculator() {
		Operations.INSTANCE.reset();
		calculator = new Calculator(display);
		calculator.setClearText(true);
	}

	private void click(String... buttons) {
		for (String button : buttons) {
			calculator.handleButtonClick(button);
		}
	}

	@Test
	void showsTheTypedDigits() {
		click("1", "2", ".", "5");
		assertEquals("12.5", display.getDisplayText());
	}

	@Test
	void adds() {
		click("2", "+", "3", "=");
		assertEquals("5.0", display.getDisplayText());
	}

	@Test
	void subtracts() {
		click("9", "-", "4", "=");
		assertEquals("5.0", display.getDisplayText());
	}

	@Test
	void squares() {
		click("7", "x²");
		assertEquals("49.0", display.getDisplayText());
	}

	@Test
	void continuesWithTheResult() {
		click("2", "+", "3", "=", "-", "1", "=");
		assertEquals("4.0", display.getDisplayText());
	}

	@Test
	void showsTheIntermediateResultOfAChain() {
		click("2", "+", "3", "+");
		assertEquals("5.0", display.getDisplayText());
		click("4", "=");
		assertEquals("9.0", display.getDisplayText());
	}
}
