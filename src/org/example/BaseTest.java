package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;


    @BeforeMethod
    public void setup() {

        driver = DriverFactory.createDriver();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        driver.get("https://www.mts.by/");


        closeCookies();
    }


    private void closeCookies() {

        try {

            By cookieButton =
                    By.xpath("//button[contains(text(),'Согласен') or contains(text(),'Принять')]");


            wait.until(
                    ExpectedConditions.elementToBeClickable(cookieButton)
            ).click();


        } catch (Exception ignored) {

            // если баннера нет — продолжаем
        }
    }


    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}