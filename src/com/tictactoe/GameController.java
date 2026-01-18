package com.tictactoe;

public class GameController {

    private Board board;
    private char currentPlayer;
    private GameMode mode;

    private static final char PLAYER_X = 'X';
    private static final char PLAYER_O = 'O';

    public GameController(GameMode mode) {
        this.mode = mode;
        this.board = new Board();
        this.currentPlayer = PLAYER_X;
    }

    /* ================= BASIC GAME ================= */

    public boolean makeMove(int row, int col) {
        return board.placeMove(row, col, currentPlayer);
    }

    public void switchPlayer() {
        currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
    }

    public char getCurrentPlayer() {
        return currentPlayer;
    }

    public boolean isGameOver() {
        return board.hasWinner(PLAYER_X)
                || board.hasWinner(PLAYER_O)
                || board.isFull();
    }

    public String getGameResult() {
        if (board.hasWinner(PLAYER_X)) return "Player X wins!";
        if (board.hasWinner(PLAYER_O)) {
            return (mode == GameMode.HUMAN_VS_AI)
                    ? "Computer wins!"
                    : "Player O wins!";
        }
        return "It's a tie!";
    }

    /* ================= MODE CHECK ================= */

    public boolean isAITurn() {
        return mode == GameMode.HUMAN_VS_AI && currentPlayer == PLAYER_O;
    }

    /* ================= AI (MINIMAX) ================= */

    public int[] getBestMove() {
        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = new int[2];

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board.getCell(r, c) == ' ') {
                    board.placeMove(r, c, PLAYER_O);
                    int score = minimax(false);
                    board.undoMove(r, c);

                    if (score > bestScore) {
                        bestScore = score;
                        bestMove[0] = r;
                        bestMove[1] = c;
                    }
                }
            }
        }
        return bestMove;
    }

    private int minimax(boolean isMaximizing) {
        if (board.hasWinner(PLAYER_O)) return 1;
        if (board.hasWinner(PLAYER_X)) return -1;
        if (board.isFull()) return 0;

        int bestScore = isMaximizing
                ? Integer.MIN_VALUE
                : Integer.MAX_VALUE;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board.getCell(r, c) == ' ') {
                    board.placeMove(
                            r, c,
                            isMaximizing ? PLAYER_O : PLAYER_X
                    );

                    int score = minimax(!isMaximizing);
                    board.undoMove(r, c);

                    bestScore = isMaximizing
                            ? Math.max(score, bestScore)
                            : Math.min(score, bestScore);
                }
            }
        }
        return bestScore;
    }
}


