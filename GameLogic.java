public class GameLogic {

    private int[][] board = new int[6][7];

    public int[][] getBoard() {
        return board;
    }

    public boolean dropPiece(int col, int player) {
        for (int r = 5; r >= 0; r--) {
            if (board[r][col] == 0) {
                board[r][col] = player;
                return true;
            }
        }
        return false;
    }

    public int getAvailableRow(int col) {
        for (int r = 5; r >= 0; r--) {
            if (board[r][col] == 0) return r;
        }
        return -1;
    }

    public void resetBoard() {
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 7; c++) {
                board[r][c] = 0;
            }
        }
    }

    public boolean checkWin(int r, int c) {
        int player = board[r][c];

        return checkDirection(r, c, 1, 0, player) ||
               checkDirection(r, c, 0, 1, player) ||
               checkDirection(r, c, 1, 1, player) ||
               checkDirection(r, c, 1, -1, player);
    }

    private boolean checkDirection(int r, int c, int dr, int dc, int player) {
        int count = 1;
        count += countPieces(r, c, dr, dc, player);
        count += countPieces(r, c, -dr, -dc, player);
        return count >= 4;
    }

    private int countPieces(int r, int c, int dr, int dc, int player) {
        int count = 0;
        int row = r + dr;
        int col = c + dc;

        while (row >= 0 && row < 6 && col >= 0 && col < 7 &&
               board[row][col] == player) {
            count++;
            row += dr;
            col += dc;
        }
        return count;
    }
}