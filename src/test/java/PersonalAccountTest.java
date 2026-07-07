import helpers.AuthorizationUserHelper;
import helpers.Browser;
import helpers.DeleteUserHelper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import project.*;

import java.time.Duration;
import java.util.Random;

import static helpers.CreateUserHelper.createNewUser;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PersonalAccountTest {

    private static final String BROWSER_CHROM = "chrom";
    private static final String BROWSER_YANDEX = "yandex";
    private WebDriver driver;
    private EntranceStellarBurgers entrancePage;
    private HomePageStellarBurgers homePage;
    private ProfilePageStellarBurgers profilePage;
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
        profilePage = new ProfilePageStellarBurgers(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));


        int random = new Random().nextInt(100);
        name = "Name__" + random;
        email = "Email__" + random + "@yandex.ru";
        password = "Pass__" + random;

        createNewUser(email, password, name);
        AuthorizationUser auth = new AuthorizationUser(email, password);
        accessToken = AuthorizationUserHelper.getAccessToken(auth);
    }

    @Test
    @DisplayName("Проверка перехода по клику на «Личный кабинет»")
    public void loginLogAccount() {
        homePage.clickPersonalAccountButton();
        entrancePage.formEntrance(email, password);
        homePage.clickPersonalAccountButton();
        assertTrue(profilePage.profileDisplayedText());
    }

    @Test
    @DisplayName("Проверка перехода из личного кабинета по кнопке конструктора")
    public void ConstructorFromProfile() {
        homePage.clickPersonalAccountButton();
        entrancePage.formEntrance(email, password);
        homePage.clickPersonalAccountButton();
        homePage.clickConstructorButton();
        assertTrue(driver.getCurrentUrl().startsWith(Config.pageUrl));
    }

    @Test
    @DisplayName("Проверка перехода из личного кабинета по кнопке логотипа")
    public void LogoFromProfile() {
        homePage.clickPersonalAccountButton();
        entrancePage.formEntrance(email, password);
        homePage.clickPersonalAccountButton();
        homePage.clickLogo();
        assertTrue(homePage.checkLogToAccountDisplayed());
    }

    @Test
    @DisplayName("Выход из аккаунта по кнопке «Выйти»")
    public void logoutFromProfile() {
        homePage.clickPersonalAccountButton();
        entrancePage.formEntrance(email, password);
        homePage.clickPersonalAccountButton();
        profilePage.clickLogoutButton();
        assertTrue(entrancePage.loginFormDisplayed());
    }


    @AfterEach
    public void cleanUp() {
        driver.quit();
        if (accessToken != null) {
            DeleteUserHelper.deleteUser(accessToken);
        }
    }
}
