import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TicTacToe {
    int boardWidth = 600;
    int boardHeight = 700; // 50px for text + 50px for reset/score panel

    JFrame frame = new JFrame("Tic-Tac-Toe");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();
    JPanel controlPanel = new JPanel(); // for reset + scoreboard

    JButton[][] board = new JButton[3][3];
    String playerX = "X";
    String playerO = "O";
    String currentPlayer = playerX;

    boolean gameOver = false;
    int turns = 0;

    // Scoreboard variables
    int scoreX = 0;
    int scoreO = 0;
    int scoreTie = 0;
    JLabel scoreLabel = new JLabel();

    // New: track who should start next round
    String nextStarter = playerX;

    TicTacToe() {
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Title / status label
        textLabel.setBackground(Color.darkGray);
        textLabel.setForeground(Color.white);
        textLabel.setFont(new Font("Arial", Font.BOLD, 40));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText(currentPlayer + "'s turn.");
        textLabel.setOpaque(true);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);
        frame.add(textPanel, BorderLayout.NORTH);

        // Board setup
        boardPanel.setLayout(new GridLayout(3, 3));
        boardPanel.setBackground(Color.darkGray);
        frame.add(boardPanel, BorderLayout.CENTER);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                JButton tile = new JButton();
                board[r][c] = tile;
                boardPanel.add(tile);

                tile.setBackground(Color.darkGray);
                tile.setForeground(Color.white);
                tile.setFont(new Font("Arial", Font.BOLD, 120));
                tile.setFocusable(false);

                tile.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (gameOver) return;
                        JButton tile = (JButton) e.getSource();
                        if (tile.getText().isEmpty()) {
                            tile.setText(currentPlayer);
                            turns++;
                            checkWinner();
                            if (!gameOver) {
                                currentPlayer = currentPlayer.equals(playerX) ? playerO : playerX;
                                textLabel.setText(currentPlayer + "'s turn.");
                            }
                        }
                    }
                });
            }
        }

        // Control panel (reset + scoreboard)
        controlPanel.setLayout(new BorderLayout());

        JButton resetButton = new JButton("Restart");
        resetButton.setFont(new Font("Arial", Font.BOLD, 20));
        resetButton.setFocusPainted(false); // remove focus outline
        resetButton.addActionListener(e -> resetGame());

        scoreLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        updateScoreLabel();

        controlPanel.add(resetButton, BorderLayout.WEST);
        controlPanel.add(scoreLabel, BorderLayout.CENTER);

        frame.add(controlPanel, BorderLayout.SOUTH);
    }

    void checkWinner() {
        // horizontal
        for (int r = 0; r < 3; r++) {
            if (board[r][0].getText().isEmpty()) continue;

            if (board[r][0].getText().equals(board[r][1].getText()) &&
                    board[r][1].getText().equals(board[r][2].getText())) {
                for (int i = 0; i < 3; i++) {
                    setWinner(board[r][i]);
                }
                textLabel.setText(currentPlayer + " is the winner!");
                updateScore(currentPlayer);

                // Loser starts next
                nextStarter = currentPlayer.equals(playerX) ? playerO : playerX;

                gameOver = true;
                return;
            }
        }

        // vertical
        for (int c = 0; c < 3; c++) {
            if (board[0][c].getText().isEmpty()) continue;

            if (board[0][c].getText().equals(board[1][c].getText()) &&
                    board[1][c].getText().equals(board[2][c].getText())) {
                for (int i = 0; i < 3; i++) {
                    setWinner(board[i][c]);
                }
                textLabel.setText(currentPlayer + " is the winner!");
                updateScore(currentPlayer);

                // Loser starts next
                nextStarter = currentPlayer.equals(playerX) ? playerO : playerX;

                gameOver = true;
                return;
            }
        }

        // diagonal
        if (!board[0][0].getText().isEmpty() &&
                board[0][0].getText().equals(board[1][1].getText()) &&
                board[1][1].getText().equals(board[2][2].getText())) {
            for (int i = 0; i < 3; i++) {
                setWinner(board[i][i]);
            }
            textLabel.setText(currentPlayer + " is the winner!");
            updateScore(currentPlayer);

            // Loser starts next
            nextStarter = currentPlayer.equals(playerX) ? playerO : playerX;

            gameOver = true;
            return;
        }

        // anti-diagonal
        if (!board[0][2].getText().isEmpty() &&
                board[0][2].getText().equals(board[1][1].getText()) &&
                board[1][1].getText().equals(board[2][0].getText())) {
            setWinner(board[0][2]);
            setWinner(board[1][1]);
            setWinner(board[2][0]);
            textLabel.setText(currentPlayer + " is the winner!");
            updateScore(currentPlayer);

            // Loser starts next
            nextStarter = currentPlayer.equals(playerX) ? playerO : playerX;

            gameOver = true;
            return;
        }

        // tie
        if (turns == 9) {
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    setTie(board[r][c]);
                }
            }
            textLabel.setText("Tie!");
            scoreTie++;
            updateScoreLabel();

            // Tie → starter remains the same
            // nextStarter stays unchanged

            gameOver = true;
        }
    }

    void setWinner(JButton tile) {
        tile.setForeground(Color.green);
        tile.setBackground(Color.gray);
    }

    void setTie(JButton tile) {
        tile.setForeground(Color.orange);
        tile.setBackground(Color.gray);
    }

    void resetGame() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c].setText("");
                board[r][c].setBackground(Color.darkGray);
                board[r][c].setForeground(Color.white);
            }
        }
        turns = 0;
        gameOver = false;

        // Set first turn based on loser (or same if tie)
        currentPlayer = nextStarter;

        textLabel.setText(currentPlayer + "'s turn.");
    }

    void updateScore(String winner) {
        if (winner.equals(playerX)) {
            scoreX++;
        } else {
            scoreO++;
        }
        updateScoreLabel();
    }

    void updateScoreLabel() {
        scoreLabel.setText("   X: " + scoreX + "   O: " + scoreO + "   Ties: " + scoreTie);
    }
}
