package com.sudoku;

public class SudokuUtils {

    // Kiểm tra bàn cờ hoàn thành (không còn ô 0)
    public static boolean isComplete(SudokuData data) {
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 9; j++)
                if (data.getCell(i, j) == 0) return false;
        return true;
    }

    // Đếm tổng số ô đang bằng 0
    public static int countZeroCells(SudokuData data) {
        int count = 0;
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 9; j++)
                if (data.getCell(i, j) == 0) count++;
        return count;
    }

    // Kiểm tra tọa độ hợp lệ
    public static boolean isValidCoord(int i, int j) {
        return i >= 0 && i < 9 && j >= 0 && j < 9;
    }

    // Kiểm tra giá trị 1-9 hợp lệ
    public static boolean isValidValue(int val) {
        return val >= 1 && val <= 9;
    }
}