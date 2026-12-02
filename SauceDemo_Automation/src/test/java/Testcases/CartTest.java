package Testcases;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.CartPage;
import Pages.InventoryPage;

public class CartTest extends BaseTest{
    private InventoryPage inventoryPage;
    private CartPage cartPage;

    @BeforeMethod 
    public void setUpCartTest() {
        inventoryPage = loginAsStandardUser();
        cartPage = new CartPage(driver);
    }

    // TC_SD_CART_002
    @Test (priority = 1)
    public void verifyAddingProductToCartDiplaysProductInCart() {
        String targetProduct = "Sauce Labs Backpack";
        inventoryPage.clickAddToCartByName(targetProduct);
        
        inventoryPage.clickCartIcon();
        List<WebElement> cartItems = cartPage.getCartItems();
        Assert.assertEquals(cartItems.size(), 1, "Product should be added to cart");
        Assert.assertEquals(cartPage.getItemName(0), targetProduct, "Product name should match");
    }

    // TC_SD_CART_004
    @Test (priority = 2)
    public void validateThatProductIsRemovedWhenRemoveIsClicked() {
        String targetProduct = "Sauce Labs Backpack";
        inventoryPage.clickAddToCartByName(targetProduct);

        inventoryPage.clickCartIcon();
        cartPage.removeItemFromCart(0);
        Assert.assertEquals(cartPage.getCartItems().size(), 0, "Product should be removed from cart");
    }

    // TC_SD_CART_009
    @Test (priority = 3)
    public void validateThatInventoryPageIsDisplayedWhenClickingContinueShopping() {
        inventoryPage.clickCartIcon();
        cartPage.clickContinueShoppingButton();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }
}
