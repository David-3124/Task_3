package project;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EntranceStellarBurgers {
    private WebDriver webDriver;

    // Основное окно "Входа"
    private By emailField = By.xpath(".//input[@type='text' and @name='name']");
    private By passwordField = By.xpath(".//input[@type='password' and @name='Пароль']");
    private By logInButton = By.xpath(".//button[contains(@class, 'button_button__33qZ0')]");
    private By registerButton = By.xpath(".//a[contains(@class, 'Auth_link__1fOlj') and text()='Зарегистрироваться']");
    private By recoverPasswordButton = By.xpath(".//a[contains(@class, 'Auth_link__1fOlj') and text()='Восстановить пароль']");

    // Окно "Регистрации"
    private By nameRegisterField = By.xpath(".//div[label[text()='Имя']]//input");
    private By emailRegisterField = By.xpath(".//div[label[text()='Email']]//input");
    private By passwordlRegisterField = By.xpath(".//div[label[text()='Пароль']]//input");
    private By registerEndButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private By entranceButton = By.xpath(".//a[contains(@class, 'Auth_link__1fOlj') and text()='Войти']");

    // Окно "Восстановление пароля"
    private By emailRecoveryField = By.xpath(".//form/fieldset[1]//input[@type='text' and @name='name']");
    private By recoveryButton = By.xpath(".//button[text()='Восстановить']");

    // Текст "Некорректный пароль"
    private By passwordError = By.xpath(".//p[contains(@class, 'input__error') and contains(text(), 'Некорректный пароль')]");

    public EntranceStellarBurgers(WebDriver driver) {
        this.webDriver = driver;
    }

    @Step("Заполнить форму входа: email = {email}, password = {password}")
    public void formEntrance(String email, String password) {
        webDriver.findElement(emailField).sendKeys(email);
        webDriver.findElement(passwordField).sendKeys(password);
        webDriver.findElement(logInButton).click();
    }

    @Step("Заполнить форму регистрации: имя = {name}, email = {email}, пароль = {password}")
    public void formRegister(String name, String email, String password) {
        webDriver.findElement(registerButton).click();
        webDriver.findElement(nameRegisterField).sendKeys(name);
        webDriver.findElement(emailRegisterField).sendKeys(email);
        webDriver.findElement(passwordlRegisterField).sendKeys(password);
        webDriver.findElement(registerEndButton).click();
    }

    @Step("Заполнить форму восстановления пароля: email = {email}")
    public void formRecoverPassword(String email) {
        webDriver.findElement(recoverPasswordButton).click();
        webDriver.findElement(emailRecoveryField).sendKeys(email);
        webDriver.findElement(recoveryButton).click();
    }

    @Step("Проверить, что открылась страница входа")
    public boolean loginFormDisplayed() {
        return webDriver.findElement(logInButton).isDisplayed();
    }

    @Step("Получить текст ошибки для пароля")
    public String getPasswordErrorText() {
        return webDriver.findElement(passwordError).getText();
    }

    @Step("Кликнуть по кнопке 'Зарегистрироваться'")
    public void clickRegisterButton() {
        webDriver.findElement(registerButton).click();
    }

    @Step("Кликнуть по кнопке 'Восстановить пароль'")
    public void clickRecoverPasswordButton() {
        webDriver.findElement(recoverPasswordButton).click();
    }

    @Step("Кликнуть по кнопке 'Войти'")
    public void clickEntranceRegisterButton() {
        webDriver.findElement(entranceButton).click();
    }
}
