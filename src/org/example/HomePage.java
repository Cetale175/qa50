package org.example;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;



public class HomePage {


    private WebDriver driver;
    private WebDriverWait wait;



    public HomePage(WebDriver driver){

        this.driver = driver;

        this.wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(15)
                );
    }



    // вкладки

    private By connectionTab =
            By.xpath("//button[contains(text(),'Услуги связи')]");


    private By internetTab =
            By.xpath("//button[contains(text(),'Домашний интернет')]");


    private By installmentTab =
            By.xpath("//button[contains(text(),'Рассрочка')]");


    private By debtTab =
            By.xpath("//button[contains(text(),'Задолженность')]");





    // поля

    private By phone =
            By.id("connection-phone");


    private By sum =
            By.id("connection-sum");


    private By email =
            By.id("connection-email");





    // кнопка продолжить

    private By continueBtn =
            By.xpath(
                    "//form[@id='pay-connection']//button"
            );





    public String getPhonePlaceholder(){

        return driver.findElement(phone)
                .getAttribute("placeholder");

    }




    public String getSumPlaceholder(){

        return driver.findElement(sum)
                .getAttribute("placeholder");

    }




    public String getEmailPlaceholder(){

        return driver.findElement(email)
                .getAttribute("placeholder");

    }





    public void openInternet(){

        wait.until(
                        ExpectedConditions
                                .elementToBeClickable(internetTab)
                )
                .click();

    }





    public void openInstallment(){

        wait.until(
                        ExpectedConditions
                                .elementToBeClickable(installmentTab)
                )
                .click();

    }





    public void openDebt(){

        wait.until(
                        ExpectedConditions
                                .elementToBeClickable(debtTab)
                )
                .click();

    }





    public void openConnection(){

        wait.until(
                        ExpectedConditions
                                .elementToBeClickable(connectionTab)
                )
                .click();

    }






    public void fillConnection(
            String number,
            String amount,
            String mail
    ){


        WebElement phoneInput =
                wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(phone)
                );


        phoneInput.clear();
        phoneInput.sendKeys(number);




        WebElement sumInput =
                wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(sum)
                );


        sumInput.clear();
        sumInput.sendKeys(amount);





        WebElement emailInput =
                wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(email)
                );


        emailInput.clear();
        emailInput.sendKeys(mail);

    }






    public void clickContinue(){


        WebElement button =
                wait.until(
                        ExpectedConditions
                                .elementToBeClickable(continueBtn)
                );


        button.click();


    }



}