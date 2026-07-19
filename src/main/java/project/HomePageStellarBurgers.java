package project;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePageStellarBurgers {

    private WebDriver webDriver;

    // Основные кнопки главной страницы
    private By personalAccountButton = By.xpath(".//header//a//p[text()='Личный Кабинет']");
    private By logToAccountButton = By.xpath(".//main//section[2]//button[text()='Войти в аккаунт']");
    private By orderFeedButton = By.xpath(".//header//p[text()='Лента Заказов']");
    private By constructorButton = By.xpath(".//header//p[text()='Конструктор']");
    private By logoButton = By.xpath(".//header//div[contains(@class, 'AppHeader_header__logo__2D0X2')]");

    // Кнопки ингредиентов главной страницы
    private By bunsButton = By.xpath(".//span[text()='Булки']");
    private By saucesButton = By.xpath(".//span[text()='Соусы']");
    private By fillingsButton = By.xpath(".//span[text()='Начинки']");
    private By activeButton = By.xpath(".//div[contains(@class, 'tab_tab_type_current__2BEPc')]");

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

    @Step("Кликнуть по логотипу 'Stellar Burgers'")
    public void clickLogo() {
        webDriver.findElement(logoButton).click();
    }

    public boolean checkLogToAccountDisplayed() {
        try {
            return webDriver.findElement(personalAccountButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Кликнуть по вкладке 'Булки'")
    public void clickBunsButton() {
        webDriver.findElement(bunsButton).click();
    }

    @Step("Кликнуть по вкладке 'Соусы'")
    public void clickSaucesButton() {
        webDriver.findElement(saucesButton).click();
    }

    @Step("Кликнуть по вкладке 'Начинки'")
    public void clickFillingsButton() {
        webDriver.findElement(fillingsButton).click();
    }

    @Step("Получить текст активной вкладки")
    public String getActiveButtonText() {
        return webDriver.findElement(activeButton).getText();
    }
}
