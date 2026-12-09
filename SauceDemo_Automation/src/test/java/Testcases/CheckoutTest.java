package Testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.InventoryPage;

public class CheckoutTest extends BaseTest {

    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void setUpCheckoutTest() {
        inventoryPage = loginAsStandardUser();
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    // DF-79 - Successful Checkout
    @Test
    public void successfulCheckout() {
        String targetProduct = "Sauce Labs Backpack";

        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation("Sama", "Sherif", "12345");
        checkoutPage.clickContinue();

        Assert.assertEquals(checkoutPage.getItemName(), targetProduct);
        Assert.assertEquals(checkoutPage.getItemPrice(), "$29.99");
        Assert.assertEquals(checkoutPage.getSubtotal(), "Item total: $29.99");
        Assert.assertEquals(checkoutPage.getTax(), "Tax: $2.40");
        Assert.assertEquals(checkoutPage.getTotal(), "Total: $32.39");
        checkoutPage.clickFinish();

        Assert.assertEquals(
                checkoutPage.getCompleteHeader(),
                "Thank you for your order!"
        );
    }

    // DF-80 - Verify Error Message When First Name Is Empty
    @Test
    public void verifyErrorMessageWhenFirstNameIsEmpty() {
        String targetProduct = "Sauce Labs Backpack";

        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation("", "Sherif", "12345");
        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getErrorMessage(),
                "Error: First Name is required"
        );
    }

    // DF-81 - Verify Error Message When Last Name Is Empty
    @Test
    public void verifyErrorMessageWhenLastNameIsEmpty() {
        String targetProduct = "Sauce Labs Backpack";

        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation("Sama", "", "12345");
        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getErrorMessage(),
                "Error: Last Name is required"
        );
    }

    // DF-82 - Verify Error Message When Postal Code Is Empty
    @Test
    public void verifyErrorMessageWhenPostalCodeIsEmpty() {
        String targetProduct = "Sauce Labs Backpack";

        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation("Sama", "Sherif", "");
        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getErrorMessage(),
                "Error: Postal Code is required"
        );
    }

    // DF-83 - Verify Error Message When All Checkout Fields Are Empty
    @Test
    public void verifyErrorMessageWhenAllFieldsAreEmpty() {
        String targetProduct = "Sauce Labs Backpack";

        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation("", "", "");
        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getErrorMessage(),
                "Error: First Name is required"
        );
    }
}
