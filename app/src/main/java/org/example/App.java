package org.example;

import javax.swing.*;
import java.awt.*;

public class App extends JFrame {

  public App() {
    super("Peg Solitaire");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(500, 500);

    Game game = new Game();
    BoardPanel boardPanel = new BoardPanel(game);
    add(boardPanel, BorderLayout.CENTER);

    JMenuBar menuBar = new JMenuBar();
    JMenu gameMenu = new JMenu("Game");
    JMenuItem resetButton = new JMenuItem("Reset");

    resetButton.addActionListener(e -> {
      game.resetGame();
      boardPanel.updateBoardUI();
    });

    gameMenu.add(resetButton);
    menuBar.add(gameMenu);
    setJMenuBar(menuBar);

    setVisible(true);
  }

  public static void main(String[] args) {
    SwingUtilities.invokeLater(App::new);
  }
}
