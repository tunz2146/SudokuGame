package com.sudoku;

import java.util.Stack;

public class SudokuGame {
    private SudokuData data;
    private SudokuValidator validator;
    private int selectedNum = 1;
    private int moveCount = 0;
    private Stack<int[]> moveHistory = new Stack<>();

    public SudokuGame(SudokuData data) {
        this.data = data;
        this.validator = new SudokuValidator(data);
    }

    public void chonSo(int s) {
        if (s >= 1 && s <= 9) selectedNum = s;
    }

    // Trả về: 0=thành công, 1=trùng hàng, 2=trùng cột,
    //         3=trùng khối, 4=ô đã có số
    public int dienSo(int row, int col) {
        // Kiểm tra ô đã có số TRƯỚC TIÊN
        if (data.getCell(row, col) != 0) return 4;
        
        // Sau đó mới kiểm tra trùng
        if (validator.trungHang(selectedNum, row)) return 1;
        if (validator.trungCot(selectedNum, col))  return 2;
        if (validator.trungKhoi(selectedNum, row, col)) return 3;
        
        data.setCell(row, col, selectedNum);
        moveHistory.push(new int[]{row, col});
        moveCount++;
        return 0;
    }

    // Undo nước đi gần nhất
    public boolean undo() {
        if (moveHistory.isEmpty()) return false;
        int[] last = moveHistory.pop();
        data.setCell(last[0], last[1], 0);
        moveCount--;
        return true;
    }

    public int getSelectedNum() { return selectedNum; }
    public int getMoveCount()   { return moveCount; }
    public boolean hasHistory() { return !moveHistory.isEmpty(); }
}
