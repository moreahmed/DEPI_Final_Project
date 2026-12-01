package Testcases;

import Base.BaseTest;
import Pages.InventoryPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class InventoryTest extends BaseTest {
    private InventoryPage inventoryPage;

    @BeforeMethod
    public void setUpInventoryTest() {
        inventoryPage = loginAsStandardUser();
    }

    // TC_SD_PLP_001
    @Test(priority = 1)
    public void verifyRequiredInventoryElementsDisplayed() {
        Assert.assertTrue(inventoryPage.isAppLogoDisplayed(), "Swag Labs logo should be displayed");
        Assert.assertTrue(inventoryPage.isMenuButtonDisplayed(), "Navigation menu button should be displayed");
        Assert.assertTrue(inventoryPage.isCartIconDisplayed(), "Shopping cart icon should be displayed");
        Assert.assertTrue(inventoryPage.isPageTitleDisplayed(), "Products heading should be displayed");
        Assert.assertTrue(inventoryPage.isSortDropdownDisplayed(), "Product sorting dropdown should be displayed");
        Assert.assertTrue(inventoryPage.isInventoryDisplayed(), "Product inventory should be displayed");
    }

    // TC_SD_PLP_002
    @Test(priority = 2)
    public void verifyEachProductDisplaysNameDescriptionAndPrice() {
        List<WebElement> items = inventoryPage.getInventoryItems();
        Assert.assertFalse(items.isEmpty(), "Inventory list should not be empty");

        for (WebElement item : items) {
            String name = item.findElement(By.className("inventory_item_name")).getText().trim();
            String desc = item.findElement(By.className("inventory_item_desc")).getText().trim();
            String price = item.findElement(By.className("inventory_item_price")).getText().trim();

            Assert.assertFalse(name.isEmpty(), "Product name should not be empty");
            Assert.assertFalse(desc.isEmpty(), "Product description should not be empty for: " + name);
            Assert.assertTrue(price.startsWith("$") && price.length() > 1,
                    "Product price should be formatted with '$' for: " + name);
        }
    }

    // TC_SD_PLP_003
    @Test(priority = 3)
    public void navigateToPdpByClickingProductName() {
        String targetProduct = "Sauce Labs Backpack";
        String expectedDesc = inventoryPage.getProductDescriptionByName(targetProduct);
        String expectedPrice = inventoryPage.getProductPriceByName(targetProduct);
        String expectedImgSrc = inventoryPage.getProductImageSrcByName(targetProduct);

        inventoryPage.clickProductName(targetProduct);

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory-item.html"),
                "URL should navigate to Product Details Page");
        Assert.assertEquals(inventoryPage.getPdpName(), targetProduct);
        Assert.assertEquals(inventoryPage.getPdpDescription(), expectedDesc);
        Assert.assertEquals(inventoryPage.getPdpPrice(), expectedPrice);
        Assert.assertEquals(inventoryPage.getPdpImageSrc(), expectedImgSrc);
    }

    // TC_SD_PLP_004
    @Test(priority = 4)
    public void navigateToPdpByClickingProductImage() {
        String targetProduct = "Sauce Labs Backpack";
        String expectedDesc = inventoryPage.getProductDescriptionByName(targetProduct);
        String expectedPrice = inventoryPage.getProductPriceByName(targetProduct);
        String expectedImgSrc = inventoryPage.getProductImageSrcByName(targetProduct);

        inventoryPage.clickProductImage(targetProduct);

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory-item.html"),
                "URL should navigate to Product Details Page");
        Assert.assertEquals(inventoryPage.getPdpName(), targetProduct);
        Assert.assertEquals(inventoryPage.getPdpDescription(), expectedDesc);
        Assert.assertEquals(inventoryPage.getPdpPrice(), expectedPrice);
        Assert.assertEquals(inventoryPage.getPdpImageSrc(), expectedImgSrc);
    }

    // TC_SD_PLP_005
    @Test(priority = 5)
    public void verifyProductDescriptionsVisibleWithoutTruncation() {
        String targetProduct = "Sauce Labs Backpack";
        inventoryPage.clickProductName(targetProduct);

        WebElement descElement = driver.findElement(By.className("inventory_details_desc"));
        Assert.assertTrue(descElement.isDisplayed(), "Product description should be visible on PDP");
        Assert.assertFalse(descElement.getText().trim().isEmpty(), "Product description text should not be missing");
    }

    // TC_SD_PLP_006
    @Test(priority = 6)
    public void addProductToCartFromPlp() {
        String targetProduct = "Sauce Labs Backpack";
        inventoryPage.clickAddToCartByName(targetProduct);

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1",
                "Cart badge should display 1 after adding one product");

        inventoryPage.clickCartIcon();
        Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"),
                "User should be navigated to the cart page");
        Assert.assertTrue(driver.getPageSource().contains(targetProduct),
                "Selected product should appear in the shopping cart");
    }

    // TC_SD_PLP_007
    @Test(priority = 7)
    public void addToCartButtonChangesToRemove() {
        String targetProduct = "Sauce Labs Backpack";
        inventoryPage.clickAddToCartByName(targetProduct);

        Assert.assertEquals(inventoryPage.getProductButtonTextByName(targetProduct), "Remove",
                "Button text should change to 'Remove' after adding product to cart");
    }

    // TC_SD_PDP_001
    @Test(priority = 8)
    public void verifyRequiredPdpElementsDisplayed() {
        inventoryPage.clickProductName("Sauce Labs Backpack");

        Assert.assertTrue(inventoryPage.isPdpImageDisplayed());
        Assert.assertFalse(inventoryPage.getPdpName().isEmpty());
        Assert.assertFalse(inventoryPage.getPdpDescription().isEmpty());
        Assert.assertFalse(inventoryPage.getPdpPrice().isEmpty());
        Assert.assertTrue(inventoryPage.isPdpAddToCartButtonDisplayed());
        Assert.assertTrue(inventoryPage.isBackToProductsButtonDisplayed());
        Assert.assertTrue(inventoryPage.isMenuButtonDisplayed());
        Assert.assertTrue(inventoryPage.isCartIconDisplayed());
    }

    // TC_SD_PDP_003
    @Test(priority = 10)
    public void verifyAllProductsOpenTheirCorrectPdp() {

        List<String> productNames = inventoryPage.getProductNames();

        for (String productName : productNames) {

            String expectedDesc = inventoryPage.getProductDescriptionByName(productName);
            String expectedPrice = inventoryPage.getProductPriceByName(productName);
            String expectedImgSrc = inventoryPage.getProductImageSrcByName(productName);

            inventoryPage.clickProductName(productName);

            Assert.assertEquals(inventoryPage.getPdpName(), productName);
            Assert.assertEquals(inventoryPage.getPdpDescription(), expectedDesc);
            Assert.assertEquals(inventoryPage.getPdpPrice(), expectedPrice);
            Assert.assertEquals(inventoryPage.getPdpImageSrc(), expectedImgSrc);

            inventoryPage.clickBackToProducts();
        }
    }


}