import java.util.Random;

public class AIPlayer {

    public int chooseMove(GameLogic game) {

        int[][] board = game.getBoard();

        // Try to win
        for (int c = 0; c < 7; c++) {
            int r = game.getAvailableRow(c);
            if (r != -1) {
                board[r][c] = 2;
                if (game.checkWin(r, c)) {
                    board[r][c] = 0;
                    return c;
                }
                board[r][c] = 0;
            }
        }

        // Block player
        for (int c = 0; c < 7; c++) {
            int r = game.getAvailableRow(c);
            if (r != -1) {
                board[r][c] = 1;
                if (game.checkWin(r, c)) {
                    board[r][c] = 0;
                    return c;
                }
                board[r][c] = 0;
            }
        }

        // Random move
        Random rand = new Random();
        int col;
        do {
            col = rand.nextInt(7);
        } while (game.getAvailableRow(col) == -1);

        return col;
    }
}