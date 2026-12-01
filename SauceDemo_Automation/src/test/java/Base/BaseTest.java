package Base;

import Pages.InventoryPage;
import Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    public WebDriver driver;
    public LoginPage loginPage;
    @BeforeClass
    public void setup(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        loginPage= new LoginPage(driver);
    }

    @BeforeMethod
    public void openLoginPage() {
        driver.get("https://www.saucedemo.com/");
    }

    public InventoryPage loginAsStandardUser() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        return new InventoryPage(driver);
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
