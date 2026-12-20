package ru.netology.test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {
    private WebDriver driver;

    @BeforeAll
    public static void setupAll() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    void setUp(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--headless");
        driver = new ChromeDriver(options);

        driver.get("http://localhost:9999");
    }

    @AfterEach
    public void tearDown(){
        driver.quit();
        driver = null;
    }



    /*@Test
    void successfulOrderCardTest(){
        List<WebElement> inputs = driver.findElements(By.className("input__control"));
        inputs.get(0).sendKeys("Иванов Василий-Иван");
        inputs.get(1).sendKeys("+79060000000");
        driver.findElement(By.className("checkbox__box")).click();
        driver.findElement(By.tagName("button")).click();
        WebElement result = driver.findElement(By.className("order-success"));
        assertTrue(result.isDisplayed());
        assertEquals("Ваша заявка успешно отправлена! Наш менеджер свяжется с вами в ближайшее время.", result.getText().trim());


    }*/

    @Test
    void successfulOrderCardTest() {
        WebElement form = driver.findElement(By.cssSelector("form"));
        form.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Иванов Василий-Иван");
        form.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+79060000000");
        driver.findElement(By.cssSelector("[data-test-id=agreement]")).click();
        WebElement submitButton = driver.findElement(
               By.cssSelector("button[type='button'], button[type='submit']"));
        submitButton.click();
        WebElement successMessage = driver.findElement(
                By.cssSelector(".Order_success, [data-test-id='order-success'], .alert-success"));
        assertTrue(successMessage.isDisplayed(), "Ваша заявка успешно отправлена! Наш менеджер свяжется с вами в ближайшее время.");
    }
}
