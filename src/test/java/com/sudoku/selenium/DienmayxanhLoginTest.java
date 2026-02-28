package com.sudoku.selenium;

import org.testng.Assert;
import org.testng.annotations.*;

@Test(groups = {"selenium", "login"})
public class DienmayxanhLoginTest extends LoginPage {

    @BeforeMethod
    public void goToLogin() {
        goToLoginPage();
        clickDangNhap();
    }

    // TC01 - SĐT hợp lệ
    @Test(description = "TC01: SĐT hợp lệ - chuyển sang màn OTP")
    public void testValidPhone() {
        enterPhone("0901234777");
        clickTiepTuc();
        Assert.assertTrue(isOTPScreenVisible(),
            "Expected OTP screen to appear after valid phone");
    }

    // TC02 - SĐT ít hơn 10 số
    @Test(description = "TC02: SĐT ngắn - báo lỗi không hợp lệ")
    public void testShortPhone() {
        enterPhone("09123");
        clickTiepTuc();
        Assert.assertTrue(isErrorVisible(),
            "Expected error for short phone number");
        String msg = getErrorMessage();
        Assert.assertTrue(msg.contains("không hợp lệ") || msg.contains("invalid"),
            "Error message mismatch: " + msg);
    }

    // TC03 - SĐT chứa chữ cái
    @Test(description = "TC03: SĐT chứa chữ - báo lỗi định dạng")
    public void testPhoneWithLetters() {
        enterPhone("09abc12345");
        clickTiepTuc();
        Assert.assertTrue(isErrorVisible(),
            "Expected error for phone with letters");
    }

    // TC04 - SĐT trống
    @Test(description = "TC04: SĐT trống - cảnh báo nhập SĐT")
    public void testEmptyPhone() {
        enterPhone("");
        clickTiepTuc();
        Assert.assertTrue(isErrorVisible(),
            "Expected warning for empty phone");
        String msg = getErrorMessage();
        Assert.assertTrue(msg.contains("nhập") || msg.contains("trống") || msg.contains("bắt buộc"),
            "Error message mismatch: " + msg);
    }

    // TC05 - SĐT ký tự đặc biệt
    @Test(description = "TC05: SĐT ký tự đặc biệt - không cho tiếp tục")
    public void testSpecialCharPhone() {
        enterPhone("09012###89");
        clickTiepTuc();
        Assert.assertTrue(isErrorVisible(),
            "Expected error for special chars in phone");
    }
}
