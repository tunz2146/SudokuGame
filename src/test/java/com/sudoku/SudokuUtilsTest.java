package com.sudoku;

import org.testng.Assert;
import org.testng.annotations.*;

@Test(groups = {"unit", "utils"})
public class SudokuUtilsTest {
    private SudokuData data;

    @BeforeMethod
    public void setUp() {
        data = new SudokuData();
    }

    // TC19 - isComplete bàn đầy
    @Test(description = "TC19: isComplete - bàn cờ hoàn chỉnh")
    public void testIsComplete_True() {
        Assert.assertTrue(SudokuUtils.isComplete(data));
    }

    // TC20 - isComplete có ô rỗng
    @Test(description = "TC20: isComplete - có ô = 0")
    public void testIsComplete_False() {
        data.setCell(0, 0, 0);
        Assert.assertFalse(SudokuUtils.isComplete(data));
    }

    // TC21 - isValidCoord đúng
    @Test(description = "TC21: isValidCoord - tọa độ hợp lệ")
    public void testIsValidCoord_True() {
        Assert.assertTrue(SudokuUtils.isValidCoord(0, 0));
        Assert.assertTrue(SudokuUtils.isValidCoord(8, 8));
        Assert.assertTrue(SudokuUtils.isValidCoord(4, 4));
    }

    // TC22 - isValidCoord sai
    @Test(description = "TC22: isValidCoord - tọa độ không hợp lệ")
    public void testIsValidCoord_False() {
        Assert.assertFalse(SudokuUtils.isValidCoord(-1, 0));
        Assert.assertFalse(SudokuUtils.isValidCoord(9, 9));
    }

    // TC23 - isValidValue đúng
    @Test(description = "TC23: isValidValue - 1-9")
    public void testIsValidValue_True() {
        for (int v = 1; v <= 9; v++)
            Assert.assertTrue(SudokuUtils.isValidValue(v));
    }

    // TC24 - isValidValue sai
    @Test(description = "TC24: isValidValue - ngoài phạm vi")
    public void testIsValidValue_False() {
        Assert.assertFalse(SudokuUtils.isValidValue(0));
        Assert.assertFalse(SudokuUtils.isValidValue(10));
        Assert.assertFalse(SudokuUtils.isValidValue(-1));
    }
}
