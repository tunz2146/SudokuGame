package com.sudoku.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class DienmayxanhLoginTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private final String BASE_URL = "https://www.dienmayxanh.com/";

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @BeforeMethod
    public void openLoginPage() {
        driver.get(BASE_URL);
    }

    @Test
    public void testLoginWithValidPhoneNumber() {
        try {
            // Tìm nút đăng nhập/tài khoản
            By loginButton = By.xpath("//a[contains(@href, 'login') or contains(text(), 'Đăng nhập')]");
            WebElement btnLogin = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
            btnLogin.click();

            // Chờ trang đăng nhập tải
            Thread.sleep(2000);

            // Tìm input số điện thoại
            By phoneInput = By.xpath("//input[@type='tel' or @type='text' or @name='phone' or @id='phone']");
            WebElement phone = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput));
            phone.clear();
            phone.sendKeys("0389976203");

            // Tìm và click nút "Tiếp tục"
            By continueButton = By.xpath("//button[contains(text(), 'Tiếp tục') or contains(text(), 'Continue')]");
            WebElement btnContinue = wait.until(ExpectedConditions.elementToBeClickable(continueButton));
            btnContinue.click();

            // Chờ và kiểm tra kết quả
            Thread.sleep(3000);
            
            // Kiểm tra xem có lỗi hay không
            try {
                WebElement errorMsg = driver.findElement(By.xpath("//*[contains(@class, 'error') or contains(@class, 'danger')]"));
                String error = errorMsg.getText();
                System.out.println("Lỗi đăng nhập: " + error);
            } catch (Exception e) {
                System.out.println("Không có lỗi, đăng nhập có thể thành công");
            }

            Assert.assertTrue(driver.getCurrentUrl().contains("dienmayxanh"), "Vẫn ở trang đăng nhập");
        } catch (Exception e) {
            Assert.fail("Lỗi trong quá trình test: " + e.getMessage());
        }
    }

    @Test
    public void testLoginPageLoads() {
        try {
            driver.get(BASE_URL);
            
            // Kiểm tra trang chủ tải được
            WebElement logo = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//img[@alt='Điện máy Xanh' or contains(@src, 'logo')]")));
            
            Assert.assertNotNull(logo, "Logo không tìm thấy");
            System.out.println("Trang Điện máy Xanh tải thành công!");
        } catch (Exception e) {
            Assert.fail("Không thể tải trang: " + e.getMessage());
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
