package org.eclipse.example.calc.web;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class CalculatorControllerTest {

	@Autowired
	MockMvcTester mvc;

	private MvcTestResult post(String json) {
		return mvc.post().uri("/api/click").contentType(MediaType.APPLICATION_JSON).content(json).exchange();
	}

	private void assertDisplay(String button, String expected) {
		assertThat(post("{\"button\":\"" + button + "\"}")).hasStatusOk()
				.bodyJson().extractingPath("$.display").isEqualTo(expected);
	}

	@Test
	void shouldAdd() {
		assertDisplay("2", "2");
		assertDisplay("+", "2");
		assertDisplay("3", "3");
		assertDisplay("=", "5.0");
	}

	@Test
	void shouldSquare() {
		assertDisplay("7", "7");
		assertDisplay("x²", "49.0");
	}

	@Test
	void shouldRejectAMissingButton() {
		assertThat(post("{}")).hasStatus(400);
	}
}
