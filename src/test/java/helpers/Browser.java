package helpers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Browser {

    public WebDriver getWebDriver(String browserName) {
        WebDriver driver;
        switch (browserName) {
            case "chrom":
                return new ChromeDriver();
            case "yandex":
                System.setProperty("webdriver.chrome.driver", "yandexdriver.exe");
                ChromeOptions options = new ChromeOptions();
                options.setBinary("C:/Program Files/Yandex/YandexBrowser/Application/browser.exe");
                driver = new ChromeDriver(options);
                break;
            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + browserName);
        }
        return driver;
    }
}