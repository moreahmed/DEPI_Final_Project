package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
        WebDriver driver;

//Constructor
public LoginPage(WebDriver driver) {
    this.driver=driver;
}

//Locators
private By usernameField= By.id("user-name");
private By passwordField= By.id("password");
private By LoginButton= By.id("login-button");
    private By errorMessage = By.className("error-message-container");

//Actions
    public void enterUsername(String username){
        driver.findElement(usernameField).sendKeys(username);
    }
    public void enterPassword(String password){
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginButton(){
        driver.findElement(LoginButton).click();

    }
    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }


}
