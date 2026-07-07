package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;


public class PaymentTests extends BaseTest {

    @Test
    public void checkConnectionPlaceholders() {

        HomePage page = new HomePage(driver);

        Assert.assertEquals(page.getPhonePlaceholder(),
                "Номер телефона");

        Assert.assertEquals(page.getSumPlaceholder(),
                "Сумма");

        Assert.assertEquals(page.getEmailPlaceholder(),
                "E-mail для отправки чека");
    }

    @Test
    public void checkConnectionPaymentWindow(){



        HomePage homePage =
                new HomePage(driver);



        homePage.fillConnection(
                "297777777",
                "100",
                "test@test.com"
        );



        String oldUrl = driver.getCurrentUrl();



        homePage.clickContinue();




        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(40)
                );




        // ждём изменения страницы

        wait.until(
                ExpectedConditions.not(
                        ExpectedConditions.urlToBe(oldUrl)
                )
        );




        PaymentPage paymentPage =
                new PaymentPage(driver);



        paymentPage.waitPaymentPage();




        Assert.assertEquals(
                paymentPage.getAmount(),
                "100.00 BYN"
        );



        Assert.assertTrue(
                paymentPage.getButtonText()
                        .contains("100.00 BYN")
        );



        Assert.assertTrue(
                paymentPage.getPaymentInfo()
                        .contains("375297777777")
        );



        Assert.assertTrue(
                paymentPage.isVisaDisplayed()
        );


        Assert.assertTrue(
                paymentPage.isMastercardDisplayed()
        );


        Assert.assertTrue(
                paymentPage.isBelkartDisplayed()
        );

    }
}