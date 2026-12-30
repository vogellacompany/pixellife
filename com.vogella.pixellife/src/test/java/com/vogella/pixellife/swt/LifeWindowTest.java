package com.vogella.pixellife.swt;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.eclipse.swtbot.swt.finder.SWTBot;
import org.eclipse.swtbot.swt.finder.waits.DefaultCondition;
import org.eclipse.swtbot.swt.finder.waits.ICondition;
import org.junit.jupiter.api.Test;

import com.vogella.pixellife.model.Board;
import com.vogella.pixellife.patterns.PatternLibrary;

class LifeWindowTest {

    @Test
    void shouldShowNextGenerationAfterStep() throws Exception {
        UiTest.run(blinker(), bot -> {
            assertEquals("Living cells: 3", bot.labelWithId("living").getText());

            bot.buttonWithId("step").click();

            assertEquals("Generation: 1", bot.labelWithId("generation").getText());
            assertEquals("Living cells: 3", bot.labelWithId("living").getText());
        });
    }

    @Test
    void shouldToggleCellOnClick() throws Exception {
        UiTest.run(new Board(10, 10), bot -> {
            bot.canvasWithId("board").click(25, 35);

            assertEquals("Living cells: 1", bot.labelWithId("living").getText());
        });
    }

    @Test
    void shouldRemoveAllCellsOnClear() throws Exception {
        UiTest.run(blinker(), bot -> {
            bot.buttonWithId("step").click();
            bot.buttonWithId("clear").click();

            assertEquals("Generation: 0", bot.labelWithId("generation").getText());
            assertEquals("Living cells: 0", bot.labelWithId("living").getText());
        });
    }

    @Test
    void shouldRunUntilStopped() throws Exception {
        UiTest.run(blinker(), bot -> {
            bot.buttonWithId("start").click();
            assertEquals("Stop", bot.buttonWithId("start").getText());

            bot.waitUntil(generationReached(bot, 3));
            bot.buttonWithId("start").click();

            int stoppedAt = generation(bot);
            bot.sleep(500); // nothing may happen in this time
            assertEquals(stoppedAt, generation(bot));
        });
    }

    @Test
    void shouldPlaceAGliderInTheTopLeftCorner() throws Exception {
        Board board = new Board(10, 10);
        Board expected = new Board(10, 10);
        PatternLibrary.GLIDER.placeOn(expected, 0, 0);

        UiTest.run(board, bot -> {
            bot.buttonWithId("glider").click();

            assertEquals("Living cells: 5", bot.labelWithId("living").getText());
            assertEquals(expected, board);
        });
    }

    private static Board blinker() {
        Board board = new Board(5, 5);
        board.toggle(1, 2);
        board.toggle(2, 2);
        board.toggle(3, 2);
        return board;
    }

    private static int generation(SWTBot bot) {
        return Integer.parseInt(bot.labelWithId("generation").getText().replace("Generation: ", ""));
    }

    private static ICondition generationReached(SWTBot bot, int expected) {
        return new DefaultCondition() {
            @Override
            public boolean test() {
                return generation(bot) >= expected;
            }

            @Override
            public String getFailureMessage() {
                return "Generation " + expected + " was not reached";
            }
        };
    }
}
