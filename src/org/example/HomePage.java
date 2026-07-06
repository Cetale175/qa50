package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Заголовок
    private By blockTitle = By.xpath("//section[@class='pay']//h2");

    // Логотипы
    private By visaLogo = By.xpath("//img[@alt='Visa']");
    private By masterCardLogo = By.xpath("//img[@alt='MasterCard']");
    private By belkartLogo = By.xpath("//img[@alt='Белкарт']");

    // Ссылка
    private By moreInfo = By.linkText("Подробнее о сервисе");

    // Поля формы "Услуги связи"
    private By phoneField = By.id("connection-phone");
    private By sumField = By.id("connection-sum");
    private By emailField = By.id("connection-email");
    private By continueButton = By.xpath("//form[@id='pay-connection']//button");

    // Получить название блока
    public String getBlockTitle() {
        return driver.findElement(blockTitle).getText();
    }

    // Проверка логотипов
    public boolean isVisaDisplayed() {
        return driver.findElement(visaLogo).isDisplayed();
    }

    public boolean isMasterCardDisplayed() {
        return driver.findElement(masterCardLogo).isDisplayed();
    }

    public boolean isBelkartDisplayed() {
        return driver.findElement(belkartLogo).isDisplayed();
    }

    // Переход по ссылке
    public void clickMoreInfo() {
        driver.findElement(moreInfo).click();
    }

    // Заполнение формы
    public void enterPhone(String phone) {
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void enterAmount(String amount) {
        driver.findElement(sumField).sendKeys(amount);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    // Проверка открытия страницы оплаты
    public boolean isPaymentFormDisplayed() {
        return driver.getCurrentUrl().contains("payment")
                || driver.getCurrentUrl().contains("pay")
                || driver.getPageSource().contains("Оплата");
    }
}