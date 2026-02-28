package com.sudoku;

import java.util.Random;

public class SudokuGenerator {
    private SudokuData data;
    private Random rand = new Random();

    public SudokuGenerator(SudokuData data) {
        this.data = data;
    }

    // Xóa k ô ngẫu nhiên để tạo đề bài
    public void xoaBot(int k) {
        int dem = 0;
        while (dem < k) {
            int i = rand.nextInt(9);
            int j = rand.nextInt(9);
            if (data.getCell(i, j) != 0) {
                data.setCell(i, j, 0);
                dem++;
            }
        }
    }

    // Đếm số ô đã bị xóa (= 0)
    public int countEmpty() {
        int count = 0;
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 9; j++)
                if (data.getCell(i, j) == 0) count++;
        return count;
    }
}
