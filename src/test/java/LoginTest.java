import helpers.AuthorizationUserHelper;
import helpers.Browser;
import helpers.DeleteUserHelper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import project.AuthorizationUser;
import project.Config;
import project.EntranceStellarBurgers;
import project.HomePageStellarBurgers;

import java.util.Random;

import static helpers.CreateUserHelper.createNewUser;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    private static final String BROWSER_CHROM = "chrom";
    private static final String BROWSER_YANDEX = "yandex";
    private WebDriver driver;
    private EntranceStellarBurgers entrancePage;
    private HomePageStellarBurgers homePage;
    private String email;
    private String password;
    private String name;
    private String accessToken;

    @BeforeEach
    public void setUp() {
        Browser browserFactory = new Browser();
        driver = browserFactory.getWebDriver(BROWSER_YANDEX);
        driver.get(Config.pageUrl);
        homePage = new HomePageStellarBurgers(driver);
        entrancePage = new EntranceStellarBurgers(driver);

        int random = new Random().nextInt(100);
        name = "Name__" + random;
        email = "Email__" + random + "@yandex.ru";
        password = "Pass__" + random;

        createNewUser(email, password, name);
        AuthorizationUser auth = new AuthorizationUser(email, password);
        accessToken = AuthorizationUserHelper.getAccessToken(auth);
    }

    @Test
    @DisplayName("Проверка входа по кнопке «Войти в аккаунт» на главной")
    public void loginLogAccount() {
        homePage.clickLogToAccountButton();
        entrancePage.formEntrance(email, password);
        assertTrue(driver.getCurrentUrl().contains(Config.pageUrl));
    }

    @Test
    @DisplayName("Проверка входа через кнопку «Личный кабинет»")
    public void loginPersonalAccount() {
        homePage.clickPersonalAccountButton();
        entrancePage.formEntrance(email, password);
        assertTrue(driver.getCurrentUrl().contains(Config.pageUrl));
    }

    @Test
    @DisplayName("Проверка входа через кнопку в форме регистрации")
    public void loginRegistrationForm() {
        homePage.clickLogToAccountButton();
        entrancePage.clickRegisterButton();
        entrancePage.clickEntranceRegisterButton();
        entrancePage.formEntrance(email, password);
        assertTrue(driver.getCurrentUrl().contains(Config.pageUrl));
    }

    @Test
    @DisplayName("Проверка входа через кнопку в форме восстановления пароля")
    public void loginPasswordRecovery() {
        homePage.clickPersonalAccountButton();
        entrancePage.clickRecoverPasswordButton();
        entrancePage.clickEntranceRegisterButton();
        entrancePage.formEntrance(email, password);
        assertTrue(driver.getCurrentUrl().contains(Config.pageUrl));
    }

    @AfterEach
    public void cleanUp() {
        driver.quit();
        if (accessToken != null) {
            DeleteUserHelper.deleteUser(accessToken);
        }
    }
}
