package com.vogella.pixellife.swt;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.function.Consumer;

import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swtbot.swt.finder.SWTBot;
import org.eclipse.swtbot.swt.finder.utils.SWTUtils;

import com.vogella.pixellife.model.Board;

final class UiTest {

    /** Opens the window in the current thread and runs the test with a bot in a second one. */
    static void run(Board board, Consumer<SWTBot> test) throws Exception {
        Display display = Display.getDefault();
        Shell shell = new LifeWindow(display, board).open();

        var task = new FutureTask<Void>(() -> {
            try {
                test.accept(new SWTBot(shell));
            } catch (Throwable failure) {
                SWTUtils.sleep(200); // let the window paint the last change
                try {
                    SWTUtils.captureScreenshot("target/ui-test-failure.png", shell);
                } catch (RuntimeException e) {
                    failure.addSuppressed(e); // keep the original failure
                }
                throw failure;
            } finally {
                display.asyncExec(shell::dispose);
            }
        }, null);
        Thread.ofPlatform().name("ui-test").start(task);

        while (!shell.isDisposed()) {
            if (!display.readAndDispatch()) {
                display.sleep();
            }
        }
        try {
            task.get();
        } catch (ExecutionException e) {
            // keep the message of the failed assertion or of SWTBot
            if (e.getCause() instanceof Error error) {
                throw error;
            }
            throw (Exception) e.getCause();
        }
    }
}
