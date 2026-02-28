package com.sudoku.selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class LoginPage extends BasePage {
    // Locators - xác định bằng DevTools (F12) trên dienmayxanh.com
    private By btnDangNhap = By.cssSelector(".header-account a.ico-account");
    private By inputPhone  = By.cssSelector("input[placeholder*='điện thoại'], input[type='tel']");
    private By btnTiepTuc  = By.cssSelector("button[type='submit'], .btn-continue");
    private By msgError    = By.cssSelector(".error-msg, .notification, [class*='error']");
    private By msgOTP      = By.xpath("//*[contains(text(),'Mã xác nhận') or contains(text(),'OTP')]");

    public void goToLoginPage() {
        driver.get("https://www.dienmayxanh.com/");
    }

    public void clickDangNhap() {
        click(btnDangNhap);
    }

    public void enterPhone(String phone) {
        type(inputPhone, phone);
    }

    public void clickTiepTuc() {
        click(btnTiepTuc);
    }

    public String getErrorMessage() {
        try { return getText(msgError); }
        catch (Exception e) { return ""; }
    }

    public boolean isOTPScreenVisible() {
        return isVisible(msgOTP);
    }

    public boolean isErrorVisible() {
        return isVisible(msgError);
    }
}
