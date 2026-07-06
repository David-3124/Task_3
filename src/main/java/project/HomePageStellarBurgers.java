package project;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePageStellarBurgers {

    private WebDriver webDriver;

    private By personalAccountButton = By.xpath(".//header//a//p[text()='Личный Кабинет']");
    private By logToAccountButton = By.xpath(".//main//section[2]//button[text()='Войти в аккаунт']");
    private By orderFeedButton = By.xpath(".//header//p[text()='Лента Заказов']");
    private By constructorButton = By.xpath(".//header//p[text()='Конструктор']");


    public HomePageStellarBurgers(WebDriver driver) {
        this.webDriver = driver;
    }

    @Step("Кликнуть по кнопке 'Личный Кабинет'")
    public void clickPersonalAccountButton() {
        webDriver.findElement(personalAccountButton).click();
    }

    @Step("Кликнуть по кнопке 'Войти в аккаунт'")
    public void clickLogToAccountButton() {
        webDriver.findElement(logToAccountButton).click();
    }

    @Step("Кликнуть по кнопке 'Лента Заказов'")
    public void clickOrderFeedButton() {
        webDriver.findElement(orderFeedButton).click();
    }

    @Step("Кликнуть по кнопке 'Конструктор'")
    public void clickConstructorButton() {
        webDriver.findElement(constructorButton).click();
    }
}
