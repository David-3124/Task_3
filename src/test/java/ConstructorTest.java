import helpers.Browser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import project.Config;
import project.HomePageStellarBurgers;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConstructorTest {

    private static final String BROWSER = "yandex";
    private WebDriver driver;
    private HomePageStellarBurgers homePage;

    @BeforeEach
    public void setUp() {
        Browser browserFactory = new Browser();
        driver = browserFactory.getWebDriver(BROWSER);
        driver.get(Config.pageUrl);
        homePage = new HomePageStellarBurgers(driver);
    }

    @Test
    @DisplayName("Переход к разделу «Булки»")
    public void sectionsBuns() {
        homePage.clickFillingsButton();
        homePage.clickBunsButton();
        String activeTab = homePage.getActiveButtonText();
        assertEquals("Булки", activeTab);
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    public void sectionsSauces() {
        homePage.clickSaucesButton();
        String activeTab = homePage.getActiveButtonText();
        assertEquals("Соусы", activeTab);
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    public void sectionsFillings() {
        homePage.clickFillingsButton();
        String activeTab = homePage.getActiveButtonText();
        assertEquals("Начинки", activeTab);
    }

    @AfterEach
    public void cleanUp() {
        driver.quit();
    }
}
