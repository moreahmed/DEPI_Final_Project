package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class InventoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Header & Listing Locators
    private final By appLogo = By.className("app_logo");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By cartIcon = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By pageTitle = By.className("title");
    private final By sortDropdown = By.className("product_sort_container");
    private final By inventoryItems = By.className("inventory_item");
    private final By cartItemNames = By.cssSelector(".cart_list .cart_item .inventory_item_name");

    // Item Sub-element Locators
    private final By itemName = By.className("inventory_item_name");
    private final By itemDesc = By.className("inventory_item_desc");
    private final By itemPrice = By.className("inventory_item_price");
    private final By itemImage = By.cssSelector(".inventory_item_img img");
    private final By itemActionButton = By.cssSelector(".pricebar button");

    // Product Details Page (PDP) Locators
    private final By pdpName = By.className("inventory_details_name");
    private final By pdpDesc = By.className("inventory_details_desc");
    private final By pdpPrice = By.className("inventory_details_price");
    private final By pdpImage = By.className("inventory_details_img");
    private final By pdpAddToCartButton = By.id("add-to-cart");
    private final By backToProductsButton = By.id("back-to-products");

    // Header & Listing Checks
    public boolean isAppLogoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(appLogo)).isDisplayed();
    }

    public boolean isMenuButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(menuButton)).isDisplayed();
    }

    public boolean isCartIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartIcon)).isDisplayed();
    }

    public boolean isPageTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).isDisplayed();
    }

    public boolean isSortDropdownDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown)).isDisplayed();
    }

    public boolean isInventoryDisplayed() {
        List<WebElement> items = getInventoryItems();
        return !items.isEmpty() && items.get(0).isDisplayed();
    }

    public List<WebElement> getInventoryItems() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems));
        return driver.findElements(inventoryItems);
    }

    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        for (WebElement item : getInventoryItems()) {
            names.add(item.findElement(itemName).getText().trim());
        }
        return names;
    }

    public String getItemName(WebElement item) {
        return item.findElement(itemName).getText().trim();
    }

    public String getItemDescription(WebElement item) {
        return item.findElement(itemDesc).getText().trim();
    }

    public String getItemPrice(WebElement item) {
        return item.findElement(itemPrice).getText().trim();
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
        wait.until(ExpectedConditions.visibilityOfElementLocated(pdpName));
    }

    public void clickProductImage(String productName) {
        findProductCardByName(productName).findElement(itemImage).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(pdpName));
    }

    public void clickAddToCartByName(String productName) {
        WebElement card = findProductCardByName(productName);
        card.findElement(itemActionButton).click();
    }

    public void clickBackToProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(backToProductsButton)).click();
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems));
    }

    public String getProductButtonTextByName(String productName) {
        WebElement card = findProductCardByName(productName);
        return card.findElement(itemActionButton).getText().trim();
    }

    public String getCartBadgeCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText().trim();
    }

    public void clickCartIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
        wait.until(ExpectedConditions.urlContains("cart.html"));
    }

    public boolean isProductInCart(String productName) {
        List<WebElement> cartItems = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItemNames));
        for (WebElement cartItem : cartItems) {
            if (cartItem.getText().trim().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    public String getPdpName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pdpName)).getText().trim();
    }

    public String getPdpDescription() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pdpDesc)).getText().trim();
    }

    public String getPdpPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pdpPrice)).getText().trim();
    }

    public String getPdpImageSrc() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pdpImage)).getAttribute("src");
    }

    public boolean isPdpDescriptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pdpDesc)).isDisplayed();
    }

    public boolean isPdpDescriptionTruncated() {
        WebElement descEl = wait.until(ExpectedConditions.visibilityOfElementLocated(pdpDesc));
        if (!(driver instanceof JavascriptExecutor js)) {
            return false;
        }
        Boolean clipped = (Boolean) js.executeScript(
                "var el = arguments[0];" +
                        "return el.scrollWidth > el.clientWidth + 1 || el.scrollHeight > el.clientHeight + 1;",
                descEl
        );
        return Boolean.TRUE.equals(clipped);
    }

    public boolean isPdpImageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pdpImage)).isDisplayed();
    }

    public boolean isPdpAddToCartButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pdpAddToCartButton)).isDisplayed();
    }

    public boolean isBackToProductsButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(backToProductsButton)).isDisplayed();
    }

    public void clickMenuButton() {
        wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
    }

    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }
}