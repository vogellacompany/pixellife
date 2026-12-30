package org.eclipse.example.calc.web;

import org.eclipse.example.calc.internal.Calculator;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** Sends button clicks to the calculator, which all clients share. */
@RestController
class CalculatorController {

	record Click(String button) {
	}

	record Result(String display) {
	}

	private final Calculator calculator;
	private final TextDisplay display;

	CalculatorController(Calculator calculator, TextDisplay display) {
		this.calculator = calculator;
		this.display = display;
	}

	@PostMapping("/api/click")
	synchronized Result click(@RequestBody Click click) {
		if (click.button() == null || click.button().isEmpty()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The button is missing");
		}
		calculator.handleButtonClick(click.button());
		return new Result(display.getDisplayText());
	}
}
