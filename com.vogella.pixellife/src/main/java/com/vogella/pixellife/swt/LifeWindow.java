package com.vogella.pixellife.swt;

import org.eclipse.swt.SWT;
import org.eclipse.swt.graphics.GC;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Canvas;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Widget;

import com.vogella.pixellife.model.Board;
import com.vogella.pixellife.patterns.PatternLibrary;

public class LifeWindow {

    private static final int CELL_SIZE = 10;
    private static final int DELAY = 150;

    private final Display display;
    private Board board;
    private int generation;
    private boolean running;
    private final Runnable timer = this::tick;

    private Canvas canvas;
    private Label generationLabel;
    private Label livingLabel;
    private Button startButton;

    public LifeWindow(Display display, Board board) {
        this.display = display;
        this.board = board;
    }

    public Shell open() {
        Shell shell = new Shell(display);
        shell.setText("Pixel Life");
        shell.setLayout(new GridLayout());

        canvas = new Canvas(shell, SWT.BORDER | SWT.DOUBLE_BUFFERED);
        GridData data = new GridData(board.getWidth() * CELL_SIZE, board.getHeight() * CELL_SIZE);
        canvas.setLayoutData(data);
        canvas.addListener(SWT.Paint, event -> paint(event.gc));
        canvas.addListener(SWT.MouseDown, event -> toggle(event.x / CELL_SIZE, event.y / CELL_SIZE));
        setId(canvas, "board");

        Composite buttons = new Composite(shell, SWT.NONE);
        buttons.setLayout(new GridLayout(4, true));
        createButton(buttons, "step", "Step", this::step);
        startButton = createButton(buttons, "start", "Start", this::startOrStop);
        createButton(buttons, "clear", "Clear", this::clear);
        createButton(buttons, "glider", "Glider", this::placeGlider);

        generationLabel = createLabel(shell, "generation");
        livingLabel = createLabel(shell, "living");
        update();

        shell.pack();
        shell.open();
        return shell;
    }

    private Button createButton(Composite parent, String id, String text, Runnable action) {
        Button button = new Button(parent, SWT.PUSH);
        button.setText(text);
        button.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
        button.addListener(SWT.Selection, event -> action.run());
        setId(button, id);
        return button;
    }

    private Label createLabel(Composite parent, String id) {
        Label label = new Label(parent, SWT.NONE);
        label.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
        setId(label, id);
        return label;
    }

    private static void setId(Widget widget, String id) {
        widget.setData("org.eclipse.swtbot.widget.key", id);
    }

    private void step() {
        board = board.next();
        generation++;
        update();
    }

    private void startOrStop() {
        running = !running;
        startButton.setText(running ? "Stop" : "Start");
        display.timerExec(running ? DELAY : -1, timer); // -1 cancels a pending tick
    }

    private void tick() {
        if (!canvas.isDisposed()) {
            step();
            display.timerExec(DELAY, timer);
        }
    }

    private void clear() {
        board = new Board(board.getWidth(), board.getHeight());
        generation = 0;
        update();
    }

    private void placeGlider() {
        PatternLibrary.GLIDER.placeOn(board, 0, 0);
        update();
    }

    private void toggle(int x, int y) {
        if (x < board.getWidth() && y < board.getHeight()) {
            board.toggle(x, y);
            update();
        }
    }

    private void update() {
        generationLabel.setText("Generation: " + generation);
        livingLabel.setText("Living cells: " + countLivingCells());
        canvas.redraw();
    }

    private int countLivingCells() {
        int count = 0;
        for (int y = 0; y < board.getHeight(); y++) {
            for (int x = 0; x < board.getWidth(); x++) {
                if (board.isAlive(x, y)) {
                    count++;
                }
            }
        }
        return count;
    }

    private void paint(GC gc) {
        gc.setBackground(display.getSystemColor(SWT.COLOR_DARK_GREEN));
        for (int y = 0; y < board.getHeight(); y++) {
            for (int x = 0; x < board.getWidth(); x++) {
                if (board.isAlive(x, y)) {
                    gc.fillRectangle(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE - 1, CELL_SIZE - 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        Display display = new Display();
        Shell shell = new LifeWindow(display, new Board(40, 30)).open();
        while (!shell.isDisposed()) {
            if (!display.readAndDispatch()) {
                display.sleep();
            }
        }
        display.dispose();
    }
}
