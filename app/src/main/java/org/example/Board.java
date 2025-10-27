package org.example;

public class Board {

  public static final int BOARD_SIZE = 7;
  private final CellState[][] board = new CellState[BOARD_SIZE][BOARD_SIZE];

  // Standard English Peg Solitaire board
  private static final CellState[][] INITIAL_BOARD = {
      { CellState.INVALID, CellState.INVALID, CellState.PEG, CellState.PEG, CellState.PEG, CellState.INVALID, CellState.INVALID },
      { CellState.INVALID, CellState.INVALID, CellState.PEG, CellState.PEG, CellState.PEG, CellState.INVALID, CellState.INVALID },
      { CellState.PEG, CellState.PEG, CellState.PEG, CellState.PEG, CellState.PEG, CellState.PEG, CellState.PEG },
      { CellState.PEG, CellState.PEG, CellState.PEG, CellState.EMPTY, CellState.PEG, CellState.PEG, CellState.PEG },
      { CellState.PEG, CellState.PEG, CellState.PEG, CellState.PEG, CellState.PEG, CellState.PEG, CellState.PEG },
      { CellState.INVALID, CellState.INVALID, CellState.PEG, CellState.PEG, CellState.PEG, CellState.INVALID, CellState.INVALID },
      { CellState.INVALID, CellState.INVALID, CellState.PEG, CellState.PEG, CellState.PEG, CellState.INVALID, CellState.INVALID }
  };

  public Board() {
    reset();
  }

  public void reset() {
    for (int i = 0; i < BOARD_SIZE; i++) {
      for (int j = 0; j < BOARD_SIZE; j++) {
        board[i][j] = INITIAL_BOARD[i][j];
      }
    }
  }

  public CellState getPeg(int row, int col) {
    return board[row][col];
  }

  public void setPeg(int row, int col, CellState value) {
    board[row][col] = value;
  }

  public int getBoardSize() {
    return BOARD_SIZE;
  }

  public int getPegCount() {
    int pegCount = 0;
    for (CellState[] row : board) {
      for (CellState cell : row) {
        if (cell == CellState.PEG) {
          pegCount++;
        }
      }
    }
    return pegCount;
  }

  public boolean isValidMove(int fromRow, int fromCol, int toRow, int toCol) {
    if (fromRow < 0 || fromCol < 0 || toRow < 0 || toCol < 0 || fromRow >= BOARD_SIZE || fromCol >= BOARD_SIZE
        || toRow >= BOARD_SIZE || toCol >= BOARD_SIZE) {
      return false;
    }
    // Move must be to an empty hole
    if (board[toRow][toCol] != CellState.EMPTY) {
      return false;
    }
    // Move must be two spaces away
    if (Math.abs(fromRow - toRow) == 2 && fromCol == toCol) { // Vertical move
      // Check if there is a peg in between
      return board[(fromRow + toRow) / 2][fromCol] == CellState.PEG;
    } else if (Math.abs(fromCol - toCol) == 2 && fromRow == toRow) { // Horizontal move
      // Check if there is a peg in between
      return board[fromRow][(fromCol + toCol) / 2] == CellState.PEG;
    }
    return false;
  }

  public boolean canMove(int row, int col) {
    // Check up
    if (isValidMove(row, col, row - 2, col))
      return true;
    // Check down
    if (isValidMove(row, col, row + 2, col))
      return true;
    // Check left
    if (isValidMove(row, col, row, col - 2))
      return true;
    // Check right
    if (isValidMove(row, col, row, col + 2))
      return true;

    return false;
  }

  public boolean isGameOver() {
    for (int i = 0; i < BOARD_SIZE; i++) {
      for (int j = 0; j < BOARD_SIZE; j++) {
        if (board[i][j] == CellState.PEG) { // For each peg
          // Check for valid moves around it
          if (canMove(i, j)) {
            return false; // Game is not over
          }
        }
      }
    }
    return true;
  }
}
