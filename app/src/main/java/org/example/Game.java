package org.example;

public class Game {

    private final Board board;
    private int selectedRow = -1;
    private int selectedCol = -1;

    public Game() {
        this.board = new Board();
    }

    public Board getBoard() {
        return board;
    }

    public void selectPeg(int row, int col) {
        if (board.getPeg(row, col) == CellState.PEG) {
            selectedRow = row;
            selectedCol = col;
        }
    }

    public void deselect() {
        selectedRow = -1;
        selectedCol = -1;
    }

    public boolean isPegSelected() {
        return selectedRow != -1;
    }

    public int getSelectedRow() {
        return selectedRow;
    }

    public int getSelectedCol() {
        return selectedCol;
    }

    public boolean moveTo(int toRow, int toCol) {
        if (!isPegSelected()) {
            return false;
        }

        if (board.isValidMove(selectedRow, selectedCol, toRow, toCol)) {
            board.setPeg(toRow, toCol, CellState.PEG);
            board.setPeg(selectedRow, selectedCol, CellState.EMPTY);
            board.setPeg((selectedRow + toRow) / 2, (selectedCol + toCol) / 2, CellState.EMPTY); // Remove jumped peg
            deselect();
            return true;
        }
        return false;
    }

    public void resetGame() {
        board.reset();
        deselect();
    }
}
