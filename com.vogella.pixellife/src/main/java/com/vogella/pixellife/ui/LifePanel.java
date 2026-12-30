package com.vogella.pixellife.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import com.vogella.pixellife.model.Board;
import com.vogella.pixellife.patterns.Pattern;
import com.vogella.pixellife.patterns.PatternLibrary;

public class LifePanel extends JPanel {

	private static final int COLS = 40;
	private static final int ROWS = 25;
	private static final int CELL = 18;

	private Board board = new Board(COLS, ROWS);
	private final Timer timer = new Timer(120, e -> {
		board = board.next();
		repaint();
	});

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
					repaint();
				}
			}
		});
		timer.start();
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
		repaint();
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
		repaint();
	}

	private JMenuBar createMenuBar() {
		JMenu patterns = new JMenu("Patterns");
		for (Pattern pattern : PatternLibrary.all()) {
			JMenuItem item = new JMenuItem(pattern.name());
			item.addActionListener(e -> showPattern(pattern));
			patterns.add(item);
		}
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
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(new Color(0x2EC4B6));
		for (int y = 0; y < ROWS; y++) {
			for (int x = 0; x < COLS; x++) {
				if (board.isAlive(x, y)) {
					g.fillRoundRect(x * CELL + 1, y * CELL + 1, CELL - 2, CELL - 2, 8, 8);
				}
			}
		}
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

			JFrame frame = new JFrame("Pixel Life");
			frame.add(panel, BorderLayout.CENTER);
			JButton clear = new JButton("Clear");
			clear.addActionListener(e -> panel.clear());
			frame.add(clear, BorderLayout.SOUTH);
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
