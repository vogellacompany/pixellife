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
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import com.vogella.pixellife.model.Board;

public class LifePanel extends JPanel {

	private static final int COLS = 30;
	private static final int ROWS = 20;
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
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.pack();
			frame.setLocationRelativeTo(null);
			frame.setVisible(true);
		});
	}
}
