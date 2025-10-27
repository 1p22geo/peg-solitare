package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BoardPanel extends JPanel implements ActionListener {

    private final Game game;
    private final JButton[][] buttons = new JButton[Board.BOARD_SIZE][Board.BOARD_SIZE];

    public BoardPanel(Game game) {
        this.game = game;
        setLayout(new GridLayout(Board.BOARD_SIZE, Board.BOARD_SIZE));
        initializeButtons();
        updateBoardUI();
    }

    private void initializeButtons() {
        Board board = game.getBoard();
        for (int i = 0; i < Board.BOARD_SIZE; i++) {
            for (int j = 0; j < Board.BOARD_SIZE; j++) {
                if (board.getPeg(i, j) != CellState.INVALID) {
                    buttons[i][j] = new JButton();
                    buttons[i][j].addActionListener(this);
                    add(buttons[i][j]);
                } else {
                    JPanel panel = new JPanel();
                    panel.setOpaque(false);
                    add(panel);
                }
            }
        }
    }

    public void updateBoardUI() {
        Board board = game.getBoard();
        for (int i = 0; i < Board.BOARD_SIZE; i++) {
            for (int j = 0; j < Board.BOARD_SIZE; j++) {
                if (buttons[i][j] != null) {
                    if (board.getPeg(i, j) == CellState.PEG) {
                        buttons[i][j].setText("O"); // Peg
                        buttons[i][j].setBackground(Color.WHITE);
                    } else if (board.getPeg(i, j) == CellState.EMPTY) {
                        buttons[i][j].setText("."); // Empty hole
                        buttons[i][j].setBackground(Color.LIGHT_GRAY);
                    }
                }
            }
        }
        if (game.isPegSelected()) {
            buttons[game.getSelectedRow()][game.getSelectedCol()].setBackground(Color.YELLOW);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clickedButton = (JButton) e.getSource();
        Board board = game.getBoard();

        for (int i = 0; i < Board.BOARD_SIZE; i++) {
            for (int j = 0; j < Board.BOARD_SIZE; j++) {
                if (buttons[i][j] == clickedButton) {
                    if (board.getPeg(i, j) == CellState.PEG) { // Clicked on a peg
                        if (game.isPegSelected()) {
                            game.deselect();
                        }
                        game.selectPeg(i, j);
                    } else if (board.getPeg(i, j) == CellState.EMPTY) { // Clicked on an empty hole
                        if (game.isPegSelected()) {
                            if (game.moveTo(i, j)) {
                                if (board.isGameOver()) {
                                    checkGameState();
                                }
                            }
                        }
                    }
                    updateBoardUI();
                    return;
                }
            }
        }
    }

    private void checkGameState() {
        int pegCount = game.getBoard().getPegCount();
        if (pegCount == 1) {
            JOptionPane.showMessageDialog(this, "You win!");
            game.resetGame();
            updateBoardUI();
        } else {
            JOptionPane.showMessageDialog(this, "Game Over! You lost. Pegs remaining: " + pegCount);
            game.resetGame();
            updateBoardUI();
        }
    }
}
