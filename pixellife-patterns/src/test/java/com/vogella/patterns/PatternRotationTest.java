package com.vogella.patterns;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@SpringBootTest
@AutoConfigureMockMvc
class PatternRotationTest {

    @Autowired
    MockMvcTester mvc;

    @Test
    void rotatesTheGliderClockwise() {
        assertThat(mvc.get().uri("/api/patterns/glider/rotated"))
                .hasStatusOk()
                .bodyJson().extractingPath("$.rows").asArray()
                .containsExactly("O..", "O.O", "OO.");
    }

    @Test
    void rotatesTheBlinkerIntoAColumn() {
        assertThat(mvc.get().uri("/api/patterns/blinker/rotated"))
                .hasStatusOk()
                .bodyJson().extractingPath("$.rows").asArray()
                .containsExactly("O", "O", "O");
    }

    @Test
    void answersNotFoundForAnUnknownPattern() {
        assertThat(mvc.get().uri("/api/patterns/spaceship/rotated"))
                .hasStatus(404);
    }
}
