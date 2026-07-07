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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationTest {

    private static final String BROWSER_CHROM = "chrom";
    private static final String BROWSER_YANDEX = "yandex";
    private WebDriver driver;
    private EntranceStellarBurgers entrancePage;
    private HomePageStellarBurgers homePage;
    private String email;
    private String password;
    private String name;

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
    }


    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    public void successfulRegistration() {
        homePage.clickPersonalAccountButton();
        entrancePage.formRegister(name, email, password);

        assertTrue(entrancePage.loginFormDisplayed());
    }

    @Test
    @DisplayName("Ошибка при коротком пароле (менее 6 символов)")
    public void registrationWithShortPassword() {
        String shortPassword = "12345";

        homePage.clickPersonalAccountButton();
        entrancePage.formRegister(name, email, shortPassword);

        String errorText = entrancePage.getPasswordErrorText();
        assertEquals("Некорректный пароль", errorText);
    }

    @AfterEach
    public void cleanUp() {
        driver.quit();
        AuthorizationUser auth = new AuthorizationUser(email, password);
        String accessToken = AuthorizationUserHelper.getAccessToken(auth);
        if (accessToken != null) {
            DeleteUserHelper.deleteUser(accessToken);
        }
    }
}