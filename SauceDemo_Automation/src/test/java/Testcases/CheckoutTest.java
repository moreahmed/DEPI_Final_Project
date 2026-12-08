
package Testcases;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;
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

        checkoutPage.fillCheckoutInformation(
                "Sama", "Sherif", "12345"
        );

        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getItemName(),
                targetProduct
        );

        Assert.assertEquals(
                checkoutPage.getItemPrice(),
                "$29.99"
        );

        Assert.assertEquals(
                checkoutPage.getSubtotal(),
                "Item total: $29.99"
        );

        Assert.assertEquals(
                checkoutPage.getTax(),
                "Tax: $2.40"
        );

        Assert.assertEquals(
                checkoutPage.getTotal(),
                "Total: $32.39"
        );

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
    // DF-84 - Verify Checkout Does Not Accept Spaces Only
    @Test
    public void verifyCheckoutDoesNotAcceptSpacesOnly() {

        String targetProduct = "Sauce Labs Backpack";

        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation("   ", "   ", "   ");
        checkoutPage.clickContinue();

        Assert.assertFalse(
                driver.getCurrentUrl().contains("checkout-step-two.html"),
                "Checkout should not accept fields containing only spaces"
        );
    }
    // DF-85 - Verify Error When Zip Code Is Too Short
    @Test
    public void verifyErrorWhenZipCodeIsTooShort() {

        String targetProduct = "Sauce Labs Backpack";

        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation("Sama", "Sherif", "1");
        checkoutPage.clickContinue();

        Assert.assertFalse(
                driver.getCurrentUrl().contains("checkout-step-two.html"),
                "Checkout should reject a Zip Code that is too short"
        );
    }
    // DF-86 - Verify Bike Light Product Details in Checkout Overview
    @Test
    public void verifyBikeLightProductDetailsInCheckoutOverview() {

        String targetProduct = "Sauce Labs Bike Light";

        // Get expected product details from Inventory page
        String expectedDescription =
                inventoryPage.getProductDescriptionByName(targetProduct);

        String expectedPrice =
                inventoryPage.getProductPriceByName(targetProduct);

        // Add product to cart
        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        // Proceed to Checkout
        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation(
                "Sama", "Sherif", "12345"
        );

        checkoutPage.clickContinue();

        // Verify product details
        Assert.assertEquals(checkoutPage.getItemName(), targetProduct);

        Assert.assertEquals(
                checkoutPage.getItemDescription(),
                expectedDescription
        );

        Assert.assertEquals(checkoutPage.getItemQuantity(), "1");

        Assert.assertEquals(checkoutPage.getItemPrice(), "$9.99");
    }
    // DF-87 - Verify Bike Light Checkout Price Calculation
    @Test
    public void verifyBikeLightCheckoutPriceCalculation() {

        String targetProduct = "Sauce Labs Bike Light";

        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation(
                "Sama", "Sherif", "12345"
        );

        checkoutPage.clickContinue();

        Assert.assertEquals(checkoutPage.getItemName(), targetProduct);
        Assert.assertEquals(checkoutPage.getItemPrice(), "$9.99");
        Assert.assertEquals(checkoutPage.getSubtotal(), "Item total: $9.99");
        Assert.assertEquals(checkoutPage.getTax(), "Tax: $0.80");
        Assert.assertEquals(checkoutPage.getTotal(), "Total: $10.79");
    }

    // DF-88 - Verify Cancel Checkout Redirects to Products Page
    @Test
    public void verifyCancelCheckoutRedirectsToProductsPage() {

        String targetProduct = "Sauce Labs Bike Light";

        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation(
                "Sama", "Sherif", "12345"
        );

        checkoutPage.clickContinue();

        checkoutPage.clickCancel();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "The user should be redirected to the Products page"
        );
    }

    // DF-89 - Verify Order Confirmation Messages
    @Test
    public void verifyOrderConfirmationMessages() {

        String targetProduct = "Sauce Labs Bike Light";

        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation(
                "Sama", "Sherif", "12345"
        );

        checkoutPage.clickContinue();

        checkoutPage.clickFinish();

        Assert.assertEquals(
                checkoutPage.getCompleteHeader(),
                "Thank you for your order!"
        );

        Assert.assertEquals(
                checkoutPage.getCompleteText(),
                "Your order has been dispatched, and will arrive just as fast as the pony can get there!"
        );
    }

    // DF-90 - Verify Back Home Redirects to Products and Cart Is Empty
    @Test
    public void verifyBackHomeRedirectsToProductsAndCartIsEmpty() {

        String targetProduct = "Sauce Labs Bike Light";

        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation(
                "Sama", "Sherif", "12345"
        );

        checkoutPage.clickContinue();

        // Complete the order to reach the Checkout Complete page
        checkoutPage.clickFinish();

        // Click Back Home
        checkoutPage.clickBackHome();

        // Verify redirection to Products page
        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "The user should be redirected to the Products page"
        );

        // Verify that the shopping cart is empty
        inventoryPage.clickCartIcon();

        Assert.assertEquals(
                cartPage.getCartItems().size(),
                0,
                "The shopping cart should be empty after clicking Back Home"
        );
    }

    // DF-91 - Verify Shopping Cart Is Empty After Back Home
    @Test
    public void verifyCartIsEmptyAfterBackHome() {

        String targetProduct = "Sauce Labs Bike Light";

        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        cartPage.clickCheckoutButton();

        checkoutPage.fillCheckoutInformation(
                "Sama", "Sherif", "12345"
        );

        checkoutPage.clickContinue();

        // Complete the order
        checkoutPage.clickFinish();

        // Return to Products page
        checkoutPage.clickBackHome();

        // Observe the shopping cart
        inventoryPage.clickCartIcon();

        Assert.assertEquals(
                cartPage.getCartItems().size(),
                0,
                "The shopping cart should be empty with no previous order items"
        );
    }

    // DF-93 - Verify Checkout Information Is Retained After Browser Back
    @Test
    public void verifyCheckoutInformationRetainedAfterBrowserBack() {

        String targetProduct = "Sauce Labs Backpack";

        // Add product to cart
        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        // Click Checkout
        cartPage.clickCheckoutButton();

        // Enter checkout information
        checkoutPage.fillCheckoutInformation(
                "Sama", "Sherif", "12345"
        );

        // Click Continue
        checkoutPage.clickContinue();

        // Verify Checkout Overview page
        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-two.html"),
                "Checkout Overview page was not displayed"
        );

        // Click browser Back button
        driver.navigate().back();

        // Verify Checkout Information page
        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-one.html"),
                "Checkout Information page was not displayed"
        );

// Verify previously entered information is retained
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(checkoutPage.getFirstNameValue(), "Sama");
        softAssert.assertEquals(checkoutPage.getLastNameValue(), "Sherif");
        softAssert.assertEquals(checkoutPage.getPostalCodeValue(), "12345");

        softAssert.assertAll();

    }

    // DF-94 - Verify Checkout Proceeds to Overview When Pressing Enter
    @Test
    public void verifyCheckoutProceedsToOverviewWhenPressingEnter() {

        String targetProduct = "Sauce Labs Backpack";

        // Add product to cart
        inventoryPage.clickAddToCartByName(targetProduct);
        inventoryPage.clickCartIcon();

        // Click Checkout
        cartPage.clickCheckoutButton();

        // Enter checkout information
        checkoutPage.fillCheckoutInformation(
                "Sama", "Sherif", "12345"
        );

        // Press Enter from Zip/Postal Code field
        checkoutPage.pressEnterOnPostalCode();

        // Verify Checkout Overview page is displayed
        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-two.html"),
                "Application did not proceed to Checkout Overview after pressing Enter"
        );
    }
        // DF-95 - Verify Browser Back Redirects to Inventory After Completing Order
        @Test
        public void verifyBrowserBackRedirectsToInventoryAfterOrderCompletion() {

            String targetProduct = "Sauce Labs Backpack";

            // Add product to cart
            inventoryPage.clickAddToCartByName(targetProduct);
            inventoryPage.clickCartIcon();

            // Proceed to Checkout
            cartPage.clickCheckoutButton();

            // Enter checkout information
            checkoutPage.fillCheckoutInformation(
                    "Sama", "Sherif", "12345"
            );

            // Continue to Checkout Overview
            checkoutPage.clickContinue();

            // Finish the order
            checkoutPage.clickFinish();

            // Verify order completion
            Assert.assertEquals(
                    checkoutPage.getCompleteHeader(),
                    "Thank you for your order!"
            );

            // Click browser Back button
            driver.navigate().back();

            // Verify redirection to Inventory page
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html"),
                    "Browser Back did not redirect to the Inventory page"
            );
        }



}



