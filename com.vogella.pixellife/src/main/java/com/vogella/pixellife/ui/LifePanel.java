package com.vogella.pixellife.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.vogella.pixellife.model.Board;
import com.vogella.pixellife.patterns.Pattern;
import com.vogella.pixellife.patterns.PatternLibrary;
import com.vogella.pixellife.patterns.RleParser;

public class LifePanel extends JPanel {

	private static final int COLS = 40;
	private static final int ROWS = 25;
	private static final int CELL = 18;
	private static final int MAX_AGE = 20;
	private static final Color YOUNG = new Color(0xA8F5EC);
	private static final Color OLD = new Color(0x14786E);

	private Board board = new Board(COLS, ROWS);
	private final JLabel livingCells = new JLabel();
	private final Timer timer = new Timer(120, e -> nextGeneration());

	public LifePanel() {
		setPreferredSize(new Dimension(COLS * CELL, ROWS * CELL));
		setBackground(new Color(0x1B1F2A));
		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				if (SwingUtilities.isRightMouseButton(e)) {
					togglePause();
				} else {
					board.toggle(e.getX() / CELL, e.getY() / CELL);
					boardChanged();
				}
			}
		});
		timer.start();
	}

	private void nextGeneration() {
		board = board.next();
		boardChanged();
	}

	/** Computes one generation if the game is paused. */
	private void step() {
		if (!timer.isRunning()) {
			nextGeneration();
		}
	}

	private void boardChanged() {
		livingCells.setText("Living cells: " + board.countLiving());
		repaint();
	}

	private void togglePause() {
		if (timer.isRunning()) {
			timer.stop();
		} else {
			timer.start();
		}
	}

	public void clear() {
		board = new Board(COLS, ROWS);
		boardChanged();
	}

	/** Replaces the board with the pattern in its middle, or shows a message if the pattern does not fit. */
	private void showPattern(Pattern pattern) {
		Board newBoard = new Board(COLS, ROWS);
		try {
			pattern.placeOn(newBoard, (COLS - pattern.width()) / 2, (ROWS - pattern.height()) / 2);
		} catch (IllegalArgumentException e) {
			JOptionPane.showMessageDialog(this, e.getMessage(), pattern.name(), JOptionPane.ERROR_MESSAGE);
			return;
		}
		board = newBoard;
		boardChanged();
	}

	private void importRle() {
		JFileChooser chooser = new JFileChooser();
		chooser.setFileFilter(new FileNameExtensionFilter("RLE patterns (*.rle)", "rle"));
		if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
			return;
		}
		Path file = chooser.getSelectedFile().toPath();
		try {
			showPattern(RleParser.parse(Files.readString(file)));
		} catch (IOException | IllegalArgumentException e) {
			JOptionPane.showMessageDialog(this, "Cannot import " + file.getFileName() + ": " + e.getMessage(), "Import RLE",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private JMenuBar createMenuBar() {
		JMenu patterns = new JMenu("Patterns");
		for (Pattern pattern : PatternLibrary.all()) {
			JMenuItem item = new JMenuItem(pattern.name());
			item.addActionListener(e -> showPattern(pattern));
			patterns.add(item);
		}
		patterns.addSeparator();
		JMenuItem importRle = new JMenuItem("Import RLE...");
		importRle.addActionListener(e -> importRle());
		patterns.add(importRle);
		JMenuBar menuBar = new JMenuBar();
		menuBar.add(patterns);
		return menuBar;
	}

	public void randomize() {
		Random random = new Random();
		board = new Board(COLS, ROWS);
		for (int y = 0; y < ROWS; y++) {
			for (int x = 0; x < COLS; x++) {
				if (random.nextInt(4) == 0) {
					board.toggle(x, y);
				}
			}
		}
		boardChanged();
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		for (int y = 0; y < ROWS; y++) {
			for (int x = 0; x < COLS; x++) {
				if (board.isAlive(x, y)) {
					g.setColor(colorOf(board.getAge(x, y)));
					g.fillRoundRect(x * CELL + 1, y * CELL + 1, CELL - 2, CELL - 2, 8, 8);
				}
			}
		}
	}

	private static Color colorOf(int age) {
		float share = (Math.min(age, MAX_AGE) - 1) / (float) (MAX_AGE - 1);
		return new Color(mix(YOUNG.getRed(), OLD.getRed(), share), mix(YOUNG.getGreen(), OLD.getGreen(), share),
				mix(YOUNG.getBlue(), OLD.getBlue(), share));
	}

	private static int mix(int from, int to, float share) {
		return Math.round(from + (to - from) * share);
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			LifePanel panel = new LifePanel();
			// a glider
			panel.board.toggle(2, 1);
			panel.board.toggle(3, 2);
			panel.board.toggle(1, 3);
			panel.board.toggle(2, 3);
			panel.board.toggle(3, 3);
			panel.boardChanged();

			JFrame frame = new JFrame("Pixel Life");
			frame.add(panel, BorderLayout.CENTER);
			JButton clear = new JButton("Clear");
			clear.addActionListener(e -> panel.clear());
			JButton step = new JButton("Step");
			step.addActionListener(e -> panel.step());
			JPanel south = new JPanel();
			south.add(clear);
			south.add(step);
			south.add(panel.livingCells);
			frame.add(south, BorderLayout.SOUTH);
			JButton random = new JButton("Random");
			random.addActionListener(e -> panel.randomize());
			frame.add(random, BorderLayout.NORTH);
			frame.setJMenuBar(panel.createMenuBar());
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.pack();
			frame.setLocationRelativeTo(null);
			frame.setVisible(true);
		});
	}
}
