package com.sudoku;

public class SudokuValidatorTest {
    private SudokuData data;

    public SudokuValidatorTest(SudokuData data) {
        this.data = data;
    }

    // Kiểm tra trùng hàng: true = bị trùng
    public boolean trungHang(int s, int row) {
        for (int j = 0; j < 9; j++)
            if (data.getCell(row, j) == s) return true;
        return false;
    }

    // Kiểm tra trùng cột: true = bị trùng
    public boolean trungCot(int s, int col) {
        for (int i = 0; i < 9; i++)
            if (data.getCell(i, col) == s) return true;
        return false;
    }
    // Kiểm tra trùng khối 3x3: true = bị trùng
    public boolean trungKhoi(int s, int row, int col) {
        int idk = (row / 3) * 3;
        int jdk = (col / 3) * 3;
        for (int i = idk; i < idk + 3; i++)
            for (int j = jdk; j < jdk + 3; j++)
                if (data.getCell(i, j) == s) return true;
        return false;
    }

    // Hợp lệ: không trùng hàng, cột, khối
    public boolean isValid(int s, int row, int col) {
        return !trungHang(s, row) && !trungCot(s, col) && !trungKhoi(s, row, col);
    }
}
