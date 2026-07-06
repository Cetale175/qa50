package org.example;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PaymentTests {

    private WebDriver driver;
    private HomePage homePage;

    @BeforeMethod
    public void setUp() {

        driver = DriverFactory.createDriver();

        driver.get("https://www.mts.by/");

        homePage = new HomePage(driver);
    }

    @Test
    public void checkBlockTitle() {

        String actual = homePage.getBlockTitle()
                .replace("\r", "")
                .replace("\n", " ")
                .replaceAll("\\s+", " ")
                .trim();

        Assert.assertEquals(
                actual.toLowerCase(),
                "онлайн пополнение без комиссии"
        );
    }

    @Test
    public void checkPaymentSystems() {

        Assert.assertTrue(homePage.isVisaDisplayed());
        Assert.assertTrue(homePage.isMasterCardDisplayed());
        Assert.assertTrue(homePage.isBelkartDisplayed());

    }

    @Test
    public void checkMoreInfoLink() {

        homePage.clickMoreInfo();

        Assert.assertTrue(driver.getCurrentUrl().contains("poryadok-oplaty"));

    }

    @Test
    public void checkContinueButton() {

        homePage.enterPhone("297777777");
        homePage.enterAmount("100");
        homePage.enterEmail("test@test.com");

        homePage.clickContinue();

        Assert.assertTrue(homePage.isPaymentFormDisplayed());

    }

    @AfterMethod
    public void tearDown() {

        driver.quit();

    }
}