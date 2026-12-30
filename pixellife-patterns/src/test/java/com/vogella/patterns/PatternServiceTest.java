package com.vogella.patterns;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class PatternServiceTest {

    private final PatternService service = new PatternService();

    @Test
    void startsWithBlockBlinkerAndGlider() {
        assertThat(service.all()).extracting(Pattern::name).containsExactlyInAnyOrder("block", "blinker", "glider");
    }

    @Test
    void findIgnoresTheCaseOfTheName() {
        assertThat(service.find("GLider")).get().extracting(Pattern::name).isEqualTo("glider");
    }

    @Test
    void findReturnsNothingForAnUnknownName() {
        assertThat(service.find("spaceship")).isEmpty();
    }

    @Test
    void addStoresAValidPattern() {
        Pattern toad = new Pattern("toad", List.of(".OOO", "OOO."));
        service.add(toad);
        assertThat(service.find("toad")).contains(toad);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = " ")
    void addRejectsAPatternWithoutAName(String name) {
        assertRejected(new Pattern(name, List.of("O")));
    }

    @ParameterizedTest
    @NullAndEmptySource
    void addRejectsAPatternWithoutRows(List<String> rows) {
        assertRejected(new Pattern("empty", rows));
    }

    @Test
    void addRejectsALongerSecondRow() {
        assertRejected(new Pattern("uneven", List.of("O", "OO")));
    }

    @Test
    void addRejectsAShorterSecondRow() {
        assertRejected(new Pattern("uneven", List.of("OO", "O")));
    }

    @Test
    void addRejectsOtherCharacters() {
        assertRejected(new Pattern("wrong", List.of("OX")));
    }

    @Test
    void addRejectsASecondPatternWithTheSameName() {
        assertThatIllegalStateException().isThrownBy(() -> service.add(new Pattern("Glider", List.of("O"))));
    }

    private void assertRejected(Pattern pattern) {
        assertThatIllegalArgumentException().isThrownBy(() -> service.add(pattern));
    }
}
