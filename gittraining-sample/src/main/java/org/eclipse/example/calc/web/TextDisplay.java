package org.eclipse.example.calc.web;

import org.eclipse.example.calc.internal.TextProvider;
import org.springframework.stereotype.Component;

/** Keeps the display text of the calculator in memory. */
@Component
class TextDisplay implements TextProvider {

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
