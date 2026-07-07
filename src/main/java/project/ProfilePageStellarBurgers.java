package project;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePageStellarBurgers {

    private WebDriver webDriver;
    private WebDriverWait wait;

    // Кнопки Текст из личного кабинета для проверки и кнопка Выход
    private By profileText = By.xpath("//p[contains(text(),'персональные данные')]");
    private By logoutButton = By.xpath(".//button[text()='Выход']");

    public ProfilePageStellarBurgers(WebDriver driver) {
        this.webDriver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Step("Проверить, что открыта страница профиля")
    public boolean profileDisplayedText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(profileText)).isDisplayed();
    }

    @Step("Кликнуть по кнопке 'Выйти'")
    public void clickLogoutButton() {
        webDriver.findElement(logoutButton).click();
    }
}