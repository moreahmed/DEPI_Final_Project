package Testcases;
import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.InventoryPage;

public class LoginTest extends BaseTest {
    // TC_SD_AUTH_002
    @Test(priority = 1)
    public void loginWithValidCredentials(){
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        //Validation
        String expectedResult = "https://www.saucedemo.com/inventory.html";
        String actualResult = driver.getCurrentUrl();
        Assert.assertEquals(actualResult, expectedResult);
    }

    // TC_SD_AUTH_003
    @Test(priority = 2)
    public void invalidUsername(){
        loginPage.enterUsername("invalid_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        //Validation
        String expectedResult = "Epic sadface: Username and password do not match any user in this service";
        String actualResult = loginPage.getErrorMessage();

        Assert.assertEquals(actualResult, expectedResult);

    }

    // TC_SD_AUTH_004
    @Test(priority = 3)
    public void invalidPassword(){
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("wrong_password");
        loginPage.clickLoginButton();

        //Validation
        String expectedResult = "Epic sadface: Username and password do not match any user in this service";
        String actualResult = loginPage.getErrorMessage();

        Assert.assertEquals(actualResult, expectedResult);

    }

    // TC_SD_AUTH_005
    @Test(priority = 4)
    public void emptyUsername() {
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        //Validation
        String expectedResult = "Epic sadface: Username is required";
        String actualResult = loginPage.getErrorMessage();

        Assert.assertEquals(actualResult, expectedResult);
    }

    // TC_SD_AUTH_006
    @Test(priority = 5)
    public void emptyPassword() {
        loginPage.enterUsername("standard_user");
        loginPage.clickLoginButton();

        //Validation
        String expectedResult = "Epic sadface: Password is required";
        String actualResult = loginPage.getErrorMessage();

        Assert.assertEquals(actualResult, expectedResult);
    }

    // TC_SD_AUTH_007
    @Test (priority = 6)
    public void lockedOutUser() {
        loginPage.enterUsername("locked_out_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        //Validation
        String expectedResult = "Epic sadface: Sorry, this user has been locked out.";
        String actualResult = loginPage.getErrorMessage();

        Assert.assertEquals(actualResult, expectedResult);
    }

    // TC_SD_AUTH_008
    @Test(priority = 7)
    public void whitespaceUsername() {
        loginPage.enterUsername("   ");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        //Validation
        String expectedResult = "Epic sadface: Username and password do not match any user in this service";
        String actualResult = loginPage.getErrorMessage();

        Assert.assertEquals(actualResult, expectedResult);
    }

    // TC_SD_AUTH_009
    @Test(priority = 8)
    public void whitespacePassword() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("   ");
        loginPage.clickLoginButton();

        //Validation
        String expectedResult = "Epic sadface: Username and password do not match any user in this service";
        String actualResult = loginPage.getErrorMessage();

        Assert.assertEquals(actualResult, expectedResult);
    }

    // TC_SD_AUTH_023 - Logout successfully
    @Test(priority = 9)
    public void logoutSuccessfully() {

        // Login
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Logout
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.clickMenuButton();
        inventoryPage.clickLogout();

        // Validation
        String expectedResult = "https://www.saucedemo.com/";
        String actualResult = driver.getCurrentUrl();

        Assert.assertEquals(actualResult, expectedResult);
    }


}
