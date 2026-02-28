package com.sudoku;

import org.testng.Assert;
import org.testng.annotations.*;

@Test(groups = {"unit", "generator"})
public class SudokuGeneratorTest {
    private SudokuData data;
    private SudokuGenerator generator;

    @BeforeMethod
    public void setUp() {
        data = new SudokuData();
        generator = new SudokuGenerator(data);
    }

    // TC17 - xoaBot với k=5
    @Test(description = "TC17: xoaBot - xóa đúng 5 ô")
    public void testXoaBot_5() {
        generator.xoaBot(5);
        Assert.assertEquals(generator.countEmpty(), 5);
    }

    // TC18 - xoaBot với k=40
    @Test(description = "TC18: xoaBot - xóa đúng 40 ô")
    public void testXoaBot_40() {
        generator.xoaBot(40);
        Assert.assertEquals(generator.countEmpty(), 40);
    }

    @Test(description = "TC: countEmpty khi bàn đầy")
    public void testCountEmpty_FullBoard() {
        Assert.assertEquals(generator.countEmpty(), 0);
    }
}
