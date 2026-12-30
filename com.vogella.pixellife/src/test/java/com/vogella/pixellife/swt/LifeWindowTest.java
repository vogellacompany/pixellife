package com.vogella.pixellife.swt;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.vogella.pixellife.model.Board;

class LifeWindowTest {

    @Test
    void shouldShowNextGenerationAfterStep() throws Exception {
        Board board = new Board(5, 5);
        board.toggle(1, 2);
        board.toggle(2, 2);
        board.toggle(3, 2);

        UiTest.run(board, bot -> {
            assertEquals("Living cells: 3", bot.labelWithId("living").getText());

            bot.buttonWithId("step").click();

            assertEquals("Generation: 1", bot.labelWithId("generation").getText());
            assertEquals("Living cells: 3", bot.labelWithId("living").getText());
        });
    }
}
