package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {
    private WebDriver driver;

    private By cartItems = By.className("cart_item");
    private By itemName = By.className("inventory_item_name");
    private By removeButton = By.cssSelector(".item_pricebar button");
    private By continueShoppingButton = By.id("continue-shopping");
    private By checkoutButton = By.id("checkout");
    
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getCartItems() {
        return driver.findElements(cartItems);
    }

    public String getItemName(int index) {
        return getCartItems().get(index).findElement(itemName).getText().trim();
    }

    public void removeItemFromCart(int index) {
        getCartItems().get(index).findElement(removeButton).click();
    }

    public void clickContinueShoppingButton() {
        driver.findElement(continueShoppingButton).click();
    }
    public void clickCheckoutButton() {
        driver.findElement(checkoutButton).click();
    }
}
