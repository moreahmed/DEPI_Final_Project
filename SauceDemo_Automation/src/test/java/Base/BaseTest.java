package Base;

import Pages.InventoryPage;
import Pages.LoginPage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    public WebDriver driver;
    public LoginPage loginPage;
    private static final String BASE_URL = "https://www.saucedemo.com/";
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);

    @BeforeClass
    public void setup() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
    }

    @BeforeMethod
    public void openLoginPage() {
        driver.get(BASE_URL);
        clearBrowserStorage();
        driver.get(BASE_URL);
    }

    public InventoryPage loginAsStandardUser() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        return new InventoryPage(driver);
    }

    public WebDriverWait getWait() {
        return new WebDriverWait(driver, DEFAULT_TIMEOUT);
    }

    private void clearBrowserStorage() {
        try {
            driver.manage().deleteAllCookies();
            if (driver instanceof JavascriptExecutor js) {
                js.executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
            }
        } catch (Exception ignored) {
        }
    }

    @AfterClass
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}