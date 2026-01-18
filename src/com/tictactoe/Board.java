package com.tictactoe;

public class Board {

    private char[][] grid;

    public Board() {
        grid = new char[3][3];
        reset();
    }

    public void reset() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = ' ';
            }
        }
    }

    public boolean placeMove(int row, int col, char player) {
        if (row < 0 || row > 2 || col < 0 || col > 2) return false;
        if (grid[row][col] != ' ') return false;

        grid[row][col] = player;
        return true;
    }

    public void undoMove(int row, int col) {
        grid[row][col] = ' ';
    }

    public char getCell(int r, int c) {
        return grid[r][c];
    }

    public boolean hasWinner(char player) {
        for (int i = 0; i < 3; i++) {
            if (checkRow(i, player) || checkCol(i, player)) return true;
        }
        return checkDiag1(player) || checkDiag2(player);
    }

    private boolean checkRow(int r, char p) {
        return grid[r][0] == p && grid[r][1] == p && grid[r][2] == p;
    }

    private boolean checkCol(int c, char p) {
        return grid[0][c] == p && grid[1][c] == p && grid[2][c] == p;
    }

    private boolean checkDiag1(char p) {
        return grid[0][0] == p && grid[1][1] == p && grid[2][2] == p;
    }

    private boolean checkDiag2(char p) {
        return grid[0][2] == p && grid[1][1] == p && grid[2][0] == p;
    }

    public boolean isFull() {
        for (char[] row : grid)
            for (char cell : row)
                if (cell == ' ') return false;
        return true;
    }
}
