import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BoardPanel extends JPanel {

    private GameLogic game;
    private Connect4GUI gui;

    public BoardPanel(GameLogic game, Connect4GUI gui) {
        this.game = game;
        this.gui = gui;

        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {

                // Get board dimensions (same as drawing)
                int size = Math.min(getWidth(), getHeight());
                int cellSize = size / 7;

                int offsetX = (getWidth() - (cellSize * 7)) / 2;
                int offsetY = (getHeight() - (cellSize * 6)) / 2;

                // Ignore clicks outside board
                if (e.getX() < offsetX || e.getX() > offsetX + cellSize * 7) return;
                if (e.getY() < offsetY || e.getY() > offsetY + cellSize * 6) return;

                // Calculate column correctly
                int col = (e.getX() - offsetX) / cellSize;

                gui.handleMove(col);
            }
        });
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int[][] board = game.getBoard();

        // Make board square for perfect alignment
        int size = Math.min(getWidth(), getHeight());
        int cellSize = size / 7;

        int offsetX = (getWidth() - (cellSize * 7)) / 2;
        int offsetY = (getHeight() - (cellSize * 6)) / 2;

        // Draw blue board background ONLY where grid is
        g.setColor(Color.BLUE);
        g.fillRect(offsetX, offsetY, cellSize * 7, cellSize * 6);

        // Draw discs
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 7; c++) {

                if (board[r][c] == 1) g.setColor(Color.RED);
                else if (board[r][c] == 2) g.setColor(Color.YELLOW);
                else g.setColor(Color.WHITE);

                int x = offsetX + c * cellSize + cellSize / 10;
                int y = offsetY + r * cellSize + cellSize / 10;

                int diameter = cellSize - (cellSize / 5);

                g.fillOval(x, y, diameter, diameter);
            }
        }
    }
}