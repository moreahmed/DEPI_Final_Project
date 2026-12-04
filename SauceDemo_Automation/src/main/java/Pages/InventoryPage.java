package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    // Header & Listing Locators
    private By appLogo = By.className("app_logo");
    private By menuButton = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link"); //ADDED BY SAMA
    private By cartIcon = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");
    private By pageTitle = By.className("title");
    private By sortDropdown = By.className("product_sort_container");
    private By inventoryItems = By.className("inventory_item");

    // Item Sub-element Locators
    private By itemName = By.className("inventory_item_name");
    private By itemDesc = By.className("inventory_item_desc");
    private By itemPrice = By.className("inventory_item_price");
    private By itemImage = By.cssSelector(".inventory_item_img img");

    // Product Details Page (PDP) Locators
    private By pdpName = By.className("inventory_details_name");
    private By pdpDesc = By.className("inventory_details_desc");
    private By pdpPrice = By.className("inventory_details_price");
    private By pdpImage = By.className("inventory_details_img");
    private By pdpAddToCartButton = By.id("add-to-cart");
    private By backToProductsButton = By.id("back-to-products");

    // Header & Listing Checks
    public boolean isAppLogoDisplayed() {
        return driver.findElement(appLogo).isDisplayed();
    }

    public boolean isMenuButtonDisplayed() {
        return driver.findElement(menuButton).isDisplayed();
    }

    public boolean isCartIconDisplayed() {
        return driver.findElement(cartIcon).isDisplayed();
    }

    public boolean isPageTitleDisplayed() {
        return driver.findElement(pageTitle).isDisplayed();
    }

    public boolean isSortDropdownDisplayed() {
        return driver.findElement(sortDropdown).isDisplayed();
    }

    public boolean isInventoryDisplayed() {
        List<WebElement> items = getInventoryItems();
        return !items.isEmpty() && items.get(0).isDisplayed();
    }

    public List<WebElement> getInventoryItems() {
        return driver.findElements(inventoryItems);
    }

    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();

        List<WebElement> items = getInventoryItems();

        for (WebElement item : items) {
            String name = item.findElement(itemName).getText();
            names.add(name);
        }

        return names;
    }

    private WebElement findProductCardByName(String productName) {
        for (WebElement item : getInventoryItems()) {
            String name = item.findElement(itemName).getText().trim();
            if (name.equalsIgnoreCase(productName)) {
                return item;
            }
        }
        throw new RuntimeException("Product not found on PLP: " + productName);
    }

    public String getProductDescriptionByName(String productName) {
        return findProductCardByName(productName).findElement(itemDesc).getText().trim();
    }

    public String getProductPriceByName(String productName) {
        return findProductCardByName(productName).findElement(itemPrice).getText().trim();
    }

    public String getProductImageSrcByName(String productName) {
        return findProductCardByName(productName).findElement(itemImage).getAttribute("src");
    }

    public void clickProductName(String productName) {
        findProductCardByName(productName).findElement(itemName).click();
    }

    public void clickProductImage(String productName) {
        findProductCardByName(productName).findElement(itemImage).click();
    }

    public void clickAddToCartByName(String productName) {
        WebElement card = findProductCardByName(productName);
        card.findElement(By.tagName("button")).click();
    }

    public void clickBackToProducts() {
        driver.findElement(backToProductsButton).click();
    }

    public String getProductButtonTextByName(String productName) {
        WebElement card = findProductCardByName(productName);
        return card.findElement(By.tagName("button")).getText().trim();
    }

    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText().trim();
    }

    public void clickCartIcon() {
        driver.findElement(cartIcon).click();
    }

    public String getPdpName() {
        return driver.findElement(pdpName).getText().trim();
    }

    public String getPdpDescription() {
        return driver.findElement(pdpDesc).getText().trim();
    }

    public String getPdpPrice() {
        return driver.findElement(pdpPrice).getText().trim();
    }

    public String getPdpImageSrc() {
        return driver.findElement(pdpImage).getAttribute("src");
    }

    public boolean isPdpImageDisplayed() {
        return driver.findElement(pdpImage).isDisplayed();
    }

    public boolean isPdpAddToCartButtonDisplayed() {
        return driver.findElement(pdpAddToCartButton).isDisplayed();
    }

    public boolean isBackToProductsButtonDisplayed() {
        return driver.findElement(backToProductsButton).isDisplayed();
    }


    public void clickMenuButton() {
        driver.findElement(menuButton).click(); //added by SAMA
    }

    public void clickLogout() {
        driver.findElement(logoutLink).click(); //added by SAMA
    }
}