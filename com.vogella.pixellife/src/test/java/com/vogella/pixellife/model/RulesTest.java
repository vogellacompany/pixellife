package com.vogella.pixellife.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RulesTest {

    @ParameterizedTest(name = "alive={0}, neighbors={1} -> {2}")
    @CsvSource({ "false,3,true", "false,2,false", "true,2,true", "true,3,true", "true,1,false", "true,4,false" })
    void followsBirthAndSurvival(boolean alive, int neighbors, boolean expected) {
        assertEquals(expected, Rules.nextState(alive, neighbors));
    }
}
