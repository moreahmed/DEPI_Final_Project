package Testcases;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PdpAccessTest extends BaseTest {

    @Override
    @BeforeMethod
    public void openLoginPage() {
        driver.get("https://www.saucedemo.com/inventory-item.html?id=4");
    }

    // TC_SD_PDP_009
    @Test
    public void verifyPdpCannotBeAccessedWithoutLogin() {

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: You can only access '/inventory-item.html' when you are logged in."
        );

        Assert.assertEquals(
                driver.getCurrentUrl(),
                "https://www.saucedemo.com/"
        );
    }
}