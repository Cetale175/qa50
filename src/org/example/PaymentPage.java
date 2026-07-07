package org.example;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class PaymentPage {


    private WebDriver driver;
    private WebDriverWait wait;



    public PaymentPage(WebDriver driver){

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(30)
        );
    }



    // страница оплаты
    private By paymentPage =
            By.cssSelector("app-payment-container");



    // сумма сверху
    private By amount =
            By.cssSelector(
                    ".pay-description__cost span"
            );



    // информация платежа
    private By paymentInfo =
            By.cssSelector(
                    ".pay-description__text span"
            );



    // кнопка оплаты
    private By payButton =
            By.cssSelector(
                    "button.colored"
            );



    // номер карты
    private By cardNumber =
            By.id("cc-number");



    // срок
    private By expiration =
            By.cssSelector(
                    "input[formcontrolname='expirationDate']"
            );



    // cvc
    private By cvc =
            By.cssSelector(
                    "input[formcontrolname='cvc']"
            );



    // holder
    private By holder =
            By.cssSelector(
                    "input[formcontrolname='holder']"
            );




    public void waitPaymentPage(){


        wait.until(
                ExpectedConditions
                        .presenceOfElementLocated(paymentPage)
        );


    }





    public String getAmount(){


        WebElement element =
                wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(amount)
                );


        return element.getText().trim();

    }




    public String getPaymentInfo(){


        return wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(paymentInfo)
                )
                .getText()
                .trim();

    }




    public String getButtonText(){


        return wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(payButton)
                )
                .getText()
                .trim();

    }





    public String getCardPlaceholder(){


        return wait.until(
                        ExpectedConditions
                                .presenceOfElementLocated(cardNumber)
                )
                .getAttribute("placeholder");

    }





    public String getExpirationPlaceholder(){


        return wait.until(
                        ExpectedConditions
                                .presenceOfElementLocated(expiration)
                )
                .getAttribute("placeholder");

    }





    public String getCvcPlaceholder(){


        return wait.until(
                        ExpectedConditions
                                .presenceOfElementLocated(cvc)
                )
                .getAttribute("placeholder");

    }





    public String getHolderPlaceholder(){


        return wait.until(
                        ExpectedConditions
                                .presenceOfElementLocated(holder)
                )
                .getAttribute("placeholder");

    }





    public boolean isVisaDisplayed(){


        return driver.findElement(
                By.cssSelector(
                        "img[src*='visa-system']"
                )
        ).isDisplayed();

    }





    public boolean isMastercardDisplayed(){


        return driver.findElement(
                By.cssSelector(
                        "img[src*='mastercard-system']"
                )
        ).isDisplayed();

    }





    public boolean isBelkartDisplayed(){


        return driver.findElement(
                By.cssSelector(
                        "img[src*='belkart-system']"
                )
        ).isDisplayed();

    }


}