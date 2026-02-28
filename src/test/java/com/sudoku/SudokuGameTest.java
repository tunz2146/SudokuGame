package com.sudoku;

import org.testng.Assert;
import org.testng.annotations.*;

@Test(groups = {"unit", "game"})
public class SudokuGameTest {
    private SudokuData data;
    private SudokuGame game;

    @BeforeMethod
    public void setUp() {
        data = new SudokuData();
        // Xóa 1 ô để test điền số
        data.setCell(0, 0, 0); // ô (0,0) = 0
        game = new SudokuGame(data);
    }

    // TC08 - chonSo hợp lệ
    @Test(description = "TC08: chonSo - số hợp lệ 1-9")
    public void testChonSo_Valid() {
        game.chonSo(5);
        Assert.assertEquals(game.getSelectedNum(), 5);
    }

    // TC09 - chonSo không hợp lệ
    @Test(description = "TC09: chonSo - số không hợp lệ")
    public void testChonSo_Invalid() {
        game.chonSo(1); // default
        game.chonSo(0); // invalid
        Assert.assertEquals(game.getSelectedNum(), 1); // không thay đổi
    }

    // TC10 - dienSo thành công
    @Test(description = "TC10: dienSo - điền vào ô trống hợp lệ")
    public void testDienSo_Success() {
        // Ô (0,0) đã = 0. Số cần điền = 6 (đúng vị trí nhưng phải không trùng)
        // Hàng 0 ban đầu: 6,1,3,5,4,9,8,2,7 -> đã xóa (0,0)=0, còn: 0,1,3,5,4,9,8,2,7
        // Số 6 không còn trong hàng 0, cột 0 = {0,9,2,8,7,1,3,4,5}, khối {0,8,4,5,7,9}
        // Số 6 không có ở hàng/cột/khối -> hợp lệ
        game.chonSo(6);
        int result = game.dienSo(0, 0);
        Assert.assertEquals(result, 0);
        Assert.assertEquals(data.getCell(0, 0), 6);
        Assert.assertEquals(game.getMoveCount(), 1);
    }

    // TC11 - dienSo ô đã có số
    @Test(description = "TC11: dienSo - ô đã có số")
    public void testDienSo_CellNotEmpty() {
        game.chonSo(1);
        int result = game.dienSo(0, 1); // ô (0,1) = 1
        Assert.assertEquals(result, 4);
    }

    // TC12 - dienSo trùng hàng
    @Test(description = "TC12: dienSo - trùng hàng")
    public void testDienSo_TrungHang() {
        game.chonSo(1); // số 1 có ở hàng 0 vị trí (0,1)
        int result = game.dienSo(0, 0); // điền 1 vào (0,0)
        Assert.assertEquals(result, 1); // trùng hàng
    }

    // TC15 - undo khi stack rỗng
    @Test(description = "TC15: undo - stack rỗng")
    public void testUndo_EmptyStack() {
        Assert.assertFalse(game.undo());
    }

    // TC16 - undo sau khi đi 1 bước
    @Test(description = "TC16: undo - sau 1 nước đi hợp lệ")
    public void testUndo_AfterOneMove() {
        game.chonSo(6);
        game.dienSo(0, 0); // điền 6 vào (0,0)
        Assert.assertEquals(game.getMoveCount(), 1);
        boolean result = game.undo();
        Assert.assertTrue(result);
        Assert.assertEquals(data.getCell(0, 0), 0);
        Assert.assertEquals(game.getMoveCount(), 0);
    }
}
