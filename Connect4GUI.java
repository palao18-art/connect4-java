import javax.swing.*;
import java.awt.*;

public class Connect4GUI extends JFrame {

    private GameLogic game = new GameLogic();
    private AIPlayer ai = new AIPlayer();

    private boolean playerOneTurn = true;
    private boolean vsComputer = false;

    private int redScore = 0;
    private int yellowScore = 0;

    private JLabel scoreLabel;
    private BoardPanel boardPanel;

    public Connect4GUI() {
        chooseMode(); // runs again after Start Over

        setTitle("Connect 4");
        setSize(720, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Scoreboard
        scoreLabel = new JLabel(getScoreText(), SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(scoreLabel, BorderLayout.NORTH);

        // Board
        boardPanel = new BoardPanel(game, this);
        add(boardPanel, BorderLayout.CENTER);

        // Controls
        JPanel controls = new JPanel();

        JButton playAgain = new JButton("Play Again");
        JButton reset = new JButton("Start Over");

        // Play Again = same mode, keep scores
        playAgain.addActionListener(e -> resetBoardOnly());

        // Start Over = FULL restart
        reset.addActionListener(e -> resetGame());

        controls.add(playAgain);
        controls.add(reset);

        add(controls, BorderLayout.SOUTH);

        setVisible(true);
    }

    //  Mode selection popup
    private void chooseMode() {
        String[] options = {"2 Players", "Vs Computer"};
        int choice = JOptionPane.showOptionDialog(
                null,
                "Choose Mode",
                "Connect 4",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        vsComputer = (choice == 1);
    }

    // player move
    public void handleMove(int col) {
        if (game.dropPiece(col, playerOneTurn ? 1 : 2)) {

            boardPanel.repaint();

            if (checkGameEnd()) return;

            playerOneTurn = !playerOneTurn;

            // computer turn
            if (vsComputer && !playerOneTurn) {
                int aiCol = ai.chooseMove(game);
                game.dropPiece(aiCol, 2);
                boardPanel.repaint();

                if (checkGameEnd()) return;

                playerOneTurn = true;
            }
        }
    }

    // Check for winner
    private boolean checkGameEnd() {
        int[][] board = game.getBoard();

        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 7; c++) {
                if (board[r][c] != 0 && game.checkWin(r, c)) {

                    if (board[r][c] == 1) redScore++;
                    else yellowScore++;

                    updateScore();

                    int choice = JOptionPane.showOptionDialog(
                            this,
                            (board[r][c] == 1 ? "Red" : "Yellow") + " Wins!",
                            "Game Over",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.INFORMATION_MESSAGE,
                            null,
                            new String[]{"Play Again", "Start Over"},
                            "Play Again"
                    );

                    if (choice == 0) resetBoardOnly();
                    else resetGame();

                    return true;
                }
            }
        }
        return false;
    }

    // Score text
    private String getScoreText() {
        return "Player 1: " + redScore + "   |   Player 2: " + yellowScore;
    }

    private void updateScore() {
        scoreLabel.setText(getScoreText());
    }

    //  Resets board only
    private void resetBoardOnly() {
        game.resetBoard();
        playerOneTurn = true;
        boardPanel.repaint();
    }

    // go back to mode selection
    private void resetGame() {

        // comfirms choice
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to start over?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        // Close current window
        this.dispose();

        // Start a brand new game (this triggers chooseMode again)
        new Connect4GUI();
    }
}