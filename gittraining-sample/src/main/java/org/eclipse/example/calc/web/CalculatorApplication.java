package org.eclipse.example.calc.web;

import org.eclipse.example.calc.Operations;
import org.eclipse.example.calc.internal.Calculator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CalculatorApplication {

	public static void main(String[] args) {
		SpringApplication.run(CalculatorApplication.class, args);
	}

	@Bean
	Calculator calculator(TextDisplay display) {
		// every Calculator registers its operations again
		Operations.INSTANCE.reset();
		Calculator calculator = new Calculator(display);
		calculator.setClearText(true);
		return calculator;
	}
}
