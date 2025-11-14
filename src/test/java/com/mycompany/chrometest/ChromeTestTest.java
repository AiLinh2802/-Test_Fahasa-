/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.chrometest;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ChromeTestTest {
    WebDriver driver = new ChromeDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    
    @BeforeAll
    public static void initAll() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
    }

    @Test
    public void testLoginRight() {
        /* Access web page */
        driver.navigate().to("https://hshop.vn/");
        assertEquals(true, driver.getTitle().contains("Hshop"));
        
        /* Check login */
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/footer/div[2]/div/div/div[3]/ul/li[2]/a")));
        driver.findElement(By.xpath("/html/body/footer/div[2]/div/div/div[3]/ul/li[2]/a")).sendKeys("\n");
        assertEquals(true, driver.getTitle().contains("Đăng nhập tài khoản"));

        /* Login is ok */
        driver.findElement(By.name("email")).sendKeys("nguyenailinh28022005@gmail.com");
        driver.findElement(By.name("password")).sendKeys("Ailinh@28022005");
        driver.findElement(By.cssSelector("input.btn.btn-style.btn_50")).click();
        assertEquals(true, driver.getTitle().contains("Trang khách hàng"));
        
        /* Searching */
        driver.findElement(By.name("query")).sendKeys("cảm biến khí\n");
        /* Selecting */
        driver.findElement(By.xpath("/html/body/div[2]/section[2]/div/div/div[1]/div/div/div[3]/form/div[2]/h3/a")).click();
        /* Select 3 items */
        driver.findElement(By.xpath("//*[@id=\"add-to-cart-form\"]/div[2]/div[2]/div/div[1]/div/button[2]")).sendKeys("\n");
        driver.findElement(By.xpath("//*[@id=\"add-to-cart-form\"]/div[2]/div[2]/div/div[1]/div/button[2]")).sendKeys("\n");
        /* Buy them */
        driver.findElement(By.cssSelector("button.btn.btn_base.normal_button.btn_add_cart.add_to_cart.btn-cart")).click();
        /* Processing sub window */
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"popup-cart-mobile\"]/div/div[3]/div")));
        driver.findElement(By.xpath("//*[@id=\"popup-cart-mobile\"]/div/div[3]/div")).click();
        
        /* Check cart */
        driver.findElement(By.xpath("/html/body/footer/div[2]/div/div/div[3]/ul/li[3]/a")).sendKeys("\n");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[2]/section[2]/div/div/div[2]/div[2]/div[2]/div/form/div[2]/div[1]/div/div[2]/span")));
        String total = driver.findElement(By.xpath("/html/body/div[2]/section[2]/div/div/div[2]/div[2]/div[2]/div/form/div[2]/div[1]/div/div[2]/span")).getText();
        assertEquals(true, total.contains("33.000₫"));
        
        driver.quit();
    }
}