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

    private static final String BROWSER_CHROM = "chrom";
    private static final String BROWSER_YANDEX = "yandex";
    private WebDriver driver;
    private HomePageStellarBurgers homePage;

    @BeforeEach
    public void setUp() {
        Browser browserFactory = new Browser();
        driver = browserFactory.getWebDriver(BROWSER_YANDEX);
        driver.get(Config.pageUrl);
        homePage = new HomePageStellarBurgers(driver);
    }

    @Test
    @DisplayName("Проверка что работают переходы к разделам:«Булки», «Соусы», «Начинки»")
    public void sectionsAssembleBurger() {

        homePage.clickFillingsButton();
        String activeTab = homePage.getActiveButtonText();
        assertEquals("Начинки", activeTab);

        homePage.clickSaucesButton();
        activeTab = homePage.getActiveButtonText();
        assertEquals("Соусы", activeTab);

        homePage.clickBunsButton();
        activeTab = homePage.getActiveButtonText();
        assertEquals("Булки", activeTab);
    }

    @AfterEach
    public void cleanUp() {
        driver.quit();
    }
}
