
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    private WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // Checkout Information Locators
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By errorMessage = By.cssSelector("[data-test='error']");
    private By continueButton = By.id("continue");
    private By cancelButton = By.id("cancel");

    // Checkout Overview Locators
    private By itemName = By.className("inventory_item_name");
    private By itemDescription = By.className("inventory_item_desc");
    private By itemPrice = By.className("inventory_item_price");
    private By itemQuantity = By.className("cart_quantity");
    private By subtotal = By.className("summary_subtotal_label");
    private By tax = By.className("summary_tax_label");
    private By total = By.className("summary_total_label");
    private By finishButton = By.id("finish");

    // Checkout Complete Locators
    private By completeHeader = By.className("complete-header");
    private By completeText = By.className("complete-text");
    private By backHomeButton = By.id("back-to-products");

    // Checkout Information Actions
    public void enterFirstName(String firstName) {
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    public void fillCheckoutInformation(
            String firstName, String lastName, String postalCode) {

        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    public void clickCancel() {
        driver.findElement(cancelButton).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public String getFirstNameValue() {
        return driver.findElement(firstNameField).getAttribute("value");
    }

    public String getLastNameValue() {
        return driver.findElement(lastNameField).getAttribute("value");
    }

    public String getPostalCodeValue() {
        return driver.findElement(postalCodeField).getAttribute("value");
    }

    public void pressEnterOnPostalCode() {
        driver.findElement(postalCodeField).sendKeys(Keys.ENTER);
    }

    // Checkout Overview Actions
    public String getItemName() {
        return driver.findElement(itemName).getText();
    }

    public String getItemDescription() {
        return driver.findElement(itemDescription).getText();
    }

    public String getItemPrice() {
        return driver.findElement(itemPrice).getText();
    }

    public String getItemQuantity() {
        return driver.findElement(itemQuantity).getText();
    }

    public String getSubtotal() {
        return driver.findElement(subtotal).getText();
    }

    public String getTax() {
        return driver.findElement(tax).getText();
    }

    public String getTotal() {
        return driver.findElement(total).getText();
    }

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    // Checkout Complete Actions
    public String getCompleteHeader() {
        return driver.findElement(completeHeader).getText();
    }

    public String getCompleteText() {
        return driver.findElement(completeText).getText();
    }

    public void clickBackHome() {
        driver.findElement(backHomeButton).click();
    }

}
