package com.sudoku;

public class SudokuData {
    private int[][] board;
    private int[][] solution;

    public SudokuData() {
        // Dữ liệu gốc từ ASM1.html
        solution = new int[][] {
            {6,1,3,5,4,9,8,2,7},
            {9,8,4,6,7,2,5,3,1},
            {2,5,7,8,3,1,6,4,9},
            {8,3,2,1,5,7,4,9,6},
            {7,4,5,3,9,6,2,1,8},
            {1,9,6,2,8,4,7,5,3},
            {3,7,8,4,1,5,9,6,2},
            {4,2,9,7,6,3,1,8,5},
            {5,6,1,9,2,8,3,7,4},
        };
        board = new int[9][9];
        copyFrom(solution);
    }

    public void copyFrom(int[][] src) {
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 9; j++)
                board[i][j] = src[i][j];
    }

    public int getCell(int i, int j)  { return board[i][j]; }
    public void setCell(int i, int j, int val) { board[i][j] = val; }
    public int[][] getBoard() { return board; }
    public int[][] getSolution() { return solution; }
    public void resetBoard() { copyFrom(solution); }
}
