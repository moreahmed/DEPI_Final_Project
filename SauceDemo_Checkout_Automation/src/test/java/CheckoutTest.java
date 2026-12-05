
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String BASE_URL = "https://www.saucedemo.com/";
    private static final String USERNAME = "standard_user";
    private static final String PASSWORD = "secret_sauce";

    private static final By FIRST_NAME = By.id("first-name");
    private static final By LAST_NAME = By.id("last-name");
    private static final By POSTAL_CODE = By.id("postal-code");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");

    // =========================
    // SETUP
    // =========================

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.manage().window().maximize();
        driver.get(BASE_URL);
    }

    // =========================
    // HELPER METHODS
    // =========================

    private void loginAndAddProduct(String productId) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("user-name")
        )).sendKeys(USERNAME);

        driver.findElement(By.id("password")).sendKeys(PASSWORD);
        driver.findElement(By.id("login-button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_list")
        ));

        driver.findElement(By.id(productId)).click();

        driver.findElement(By.className("shopping_cart_link")).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("checkout")
        )).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_NAME));
    }

    private void loginAndAddProduct() {
        loginAndAddProduct("add-to-cart-sauce-labs-backpack");
    }

    private void loginAndAddBikeLight() {
        loginAndAddProduct("add-to-cart-sauce-labs-bike-light");
    }

    private void fillCheckout(
            String firstName,
            String lastName,
            String postalCode
    ) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_NAME))
                .sendKeys(firstName);

        driver.findElement(LAST_NAME).sendKeys(lastName);
        driver.findElement(POSTAL_CODE).sendKeys(postalCode);

        driver.findElement(By.id("continue")).click();
    }

    private String getErrorMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(ERROR_MESSAGE)
        ).getText();
    }

    private void waitForCheckoutOverview() {
        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("summary_info")
        ));
    }

    private void finishOrder() {
        driver.findElement(By.id("finish")).click();

        wait.until(ExpectedConditions.urlContains("checkout-complete.html"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("complete-header")
        ));
    }

    private boolean isCartEmpty() {
        return driver.findElements(
                By.className("shopping_cart_badge")
        ).isEmpty();
    }

    // =========================
    // DF-79
    // Successful Checkout
    // =========================

    @Test
    public void successfulCheckout() {

        loginAndAddProduct();
        fillCheckout("Sama", "Sherif", "12345");

        waitForCheckoutOverview();

        Assert.assertEquals(
                driver.findElement(By.className("inventory_item_name")).getText(),
                "Sauce Labs Backpack"
        );

        Assert.assertEquals(
                driver.findElement(By.className("inventory_item_price")).getText(),
                "$29.99"
        );

        Assert.assertEquals(
                driver.findElement(By.className("summary_subtotal_label")).getText(),
                "Item total: $29.99"
        );

        Assert.assertEquals(
                driver.findElement(By.className("summary_tax_label")).getText(),
                "Tax: $2.40"
        );

        Assert.assertEquals(
                driver.findElement(By.className("summary_total_label")).getText(),
                "Total: $32.39"
        );

        finishOrder();

        Assert.assertEquals(
                driver.findElement(By.className("complete-header")).getText(),
                "Thank you for your order!"
        );
    }

    // =========================
    // DF-80
    // Empty First Name
    // =========================

    @Test
    public void checkoutWithEmptyFirstName() {

        loginAndAddProduct();
        fillCheckout("", "Sherif", "12345");

        Assert.assertEquals(
                getErrorMessage(),
                "Error: First Name is required"
        );
    }

    // =========================
    // DF-81
    // Empty Last Name
    // =========================

    @Test
    public void checkoutWithEmptyLastName() {

        loginAndAddProduct();
        fillCheckout("Sama", "", "12345");

        Assert.assertEquals(
                getErrorMessage(),
                "Error: Last Name is required"
        );
    }

    // =========================
    // DF-82
    // Empty Zip Code
    // =========================

    @Test
    public void checkoutWithEmptyZipCode() {

        loginAndAddProduct();
        fillCheckout("Sama", "Sherif", "");

        Assert.assertEquals(
                getErrorMessage(),
                "Error: Postal Code is required"
        );
    }

    // =========================
    // DF-83
    // All Fields Empty
    // =========================

    @Test
    public void checkoutWithAllFieldsEmpty() {

        loginAndAddProduct();
        fillCheckout("", "", "");

        Assert.assertEquals(
                getErrorMessage(),
                "Error: First Name is required"
        );
    }

    // =========================
    // DF-84
    // All Fields Contain Spaces
    // Known Bug: DF-97
    // =========================

    @Test
    public void checkoutWithOnlySpaces() {

        loginAndAddProduct();
        fillCheckout(" ", " ", " ");

        // Wait for either the overview page or a validation error.
        wait.until(driver ->
                driver.getCurrentUrl().contains("checkout-step-two.html")
                        || !driver.findElements(ERROR_MESSAGE).isEmpty()
        );

        boolean reachedOverview = driver.getCurrentUrl()
                .contains("checkout-step-two.html");

        Assert.assertFalse(
                reachedOverview,
                "Bug DF-97: Checkout accepts spaces-only values in required fields."
        );
    }

    // =========================
    // DF-85
    // Single Digit Zip Code
    // Known Application Bug
    // =========================

    @Test
    public void checkoutWithSingleDigitZipCode() {

        loginAndAddProduct();
        fillCheckout("Sama", "Sherif", "1");

        // Wait for either the overview page or a validation error.
        wait.until(driver ->
                driver.getCurrentUrl().contains("checkout-step-two.html")
                        || !driver.findElements(ERROR_MESSAGE).isEmpty()
        );

        boolean reachedOverview = driver.getCurrentUrl()
                .contains("checkout-step-two.html");

        Assert.assertFalse(
                reachedOverview,
                "Checkout should reject a one-digit Zip Code."
        );
    }

    // =========================
    // DF-86
    // Bike Light Product Details
    // =========================

    @Test
    public void verifyBikeLightProductDetails() {

        loginAndAddBikeLight();
        fillCheckout("Sama", "Sherif", "12345");

        waitForCheckoutOverview();

        Assert.assertEquals(
                driver.findElement(By.className("inventory_item_name")).getText(),
                "Sauce Labs Bike Light"
        );

        Assert.assertEquals(
                driver.findElement(By.className("cart_quantity")).getText(),
                "1"
        );

        Assert.assertEquals(
                driver.findElement(By.className("inventory_item_price")).getText(),
                "$9.99"
        );

        Assert.assertEquals(
                driver.findElement(By.className("inventory_item_desc")).getText(),
                "A red light isn't the desired state in testing but it sure helps when riding your bike at night. Water-resistant with 3 lighting modes, 1 AAA battery included."
        );
    }

    // =========================
    // DF-87
    // Bike Light Checkout Totals
    // =========================

    @Test
    public void verifyBikeLightCheckoutTotals() {

        loginAndAddBikeLight();
        fillCheckout("Sama", "Sherif", "12345");

        waitForCheckoutOverview();

        Assert.assertEquals(
                driver.findElement(By.className("cart_quantity")).getText(),
                "1"
        );

        Assert.assertEquals(
                driver.findElement(By.className("inventory_item_price")).getText(),
                "$9.99"
        );

        Assert.assertEquals(
                driver.findElement(By.className("summary_subtotal_label")).getText(),
                "Item total: $9.99"
        );

        Assert.assertEquals(
                driver.findElement(By.className("summary_tax_label")).getText(),
                "Tax: $0.80"
        );

        Assert.assertEquals(
                driver.findElement(By.className("summary_total_label")).getText(),
                "Total: $10.79"
        );
    }

    // =========================
    // DF-88
    // Cancel Checkout
    // =========================


    @Test
    public void cancelCheckoutReturnsToProducts() {

        loginAndAddBikeLight();
        fillCheckout("Sama", "Sherif", "12345");

        waitForCheckoutOverview();

        driver.findElement(By.id("cancel")).click();

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_list")
        ));

        String pageTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("title")
                )
        ).getText();

        Assert.assertEquals(pageTitle, "Products");

        Assert.assertTrue(
                driver.findElement(By.className("inventory_list")).isDisplayed()
        );
    }


    // =========================
    // DF-89
    // Order Confirmation Messages
    // =========================

    @Test
    public void verifyOrderConfirmationMessage() {

        loginAndAddBikeLight();
        fillCheckout("Sama", "Sherif", "12345");

        waitForCheckoutOverview();
        finishOrder();

        Assert.assertEquals(
                driver.findElement(By.className("complete-header")).getText(),
                "Thank you for your order!"
        );

        Assert.assertEquals(
                driver.findElement(By.className("complete-text")).getText(),
                "Your order has been dispatched, and will arrive just as fast as the pony can get there!"
        );
    }

    // =========================
    // DF-90
    // Back Home and Empty Cart
    // =========================

    @Test
    public void verifyBackHomeRedirectsToProductsAndCartIsEmpty() {

        loginAndAddBikeLight();
        fillCheckout("Sama", "Sherif", "12345");

        waitForCheckoutOverview();
        finishOrder();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("back-to-products")
        )).click();

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        Assert.assertEquals(
                driver.findElement(By.className("title")).getText(),
                "Products"
        );

        Assert.assertTrue(
                isCartEmpty(),
                "The shopping cart should be empty after clicking Back Home."
        );
    }

    // =========================
    // DF-91
    // Verify Cart Is Empty After Back Home
    // =========================

    @Test
    public void verifyCartIsEmptyAfterBackHome_DF91() {

        loginAndAddBikeLight();
        fillCheckout("Sama", "Sherif", "12345");

        waitForCheckoutOverview();
        finishOrder();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("back-to-products")
        )).click();

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        Assert.assertTrue(
                isCartEmpty(),
                "Shopping cart should be empty after clicking Back Home."
        );
    }

    // =========================
    // DF-93
    // Checkout Information After Browser Back
    // Known Application Bug
    // =========================

    @Test
    public void verifyCheckoutInformationRetainedAfterBrowserBack_DF93() {

        loginAndAddProduct();
        fillCheckout("Sama", "Sherif", "12345");

        waitForCheckoutOverview();

        driver.navigate().back();

        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_NAME));

        String firstName = driver.findElement(FIRST_NAME)
                .getAttribute("value");

        String lastName = driver.findElement(LAST_NAME)
                .getAttribute("value");

        String postalCode = driver.findElement(POSTAL_CODE)
                .getAttribute("value");

        Assert.assertEquals(
                firstName,
                "Sama",
                "First Name should be retained."
        );

        Assert.assertEquals(
                lastName,
                "Sherif",
                "Last Name should be retained."
        );

        Assert.assertEquals(
                postalCode,
                "12345",
                "Postal Code should be retained."
        );
    }

    // =========================
    // DF-94
    // Enter Key Checkout Navigation
    // Known Application Bug
    // =========================

    @Test
    public void verifyEnterKeyProceedsToCheckoutOverview_DF94() {

        loginAndAddProduct();

        driver.findElement(FIRST_NAME).sendKeys("Sama");
        driver.findElement(LAST_NAME).sendKeys("Sherif");
        driver.findElement(POSTAL_CODE).sendKeys("12346");

        driver.findElement(POSTAL_CODE).sendKeys(Keys.ENTER);

        wait.until(driver ->
                !driver.getCurrentUrl().contains("checkout-step-one.html")
        );

        String actualUrl = driver.getCurrentUrl();

        Assert.assertTrue(
                actualUrl.contains("checkout-step-two.html"),
                "Pressing Enter should navigate to Checkout Overview. Actual URL: "
                        + actualUrl
        );
    }

    // =========================
    // DF-95
    // Browser Back After Order Completion
    // Known Application Bug
    // =========================

    @Test
    public void verifyBrowserBackAfterOrderCompletion_DF95() {

        loginAndAddProduct();
        fillCheckout("Sama", "Sherif", "12345");

        waitForCheckoutOverview();
        finishOrder();

        driver.navigate().back();

        // Wait for either the expected Inventory page or the actual Overview page.
        wait.until(driver ->
                driver.getCurrentUrl().contains("inventory.html")
                        || driver.getCurrentUrl().contains("checkout-step-two.html")
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Browser Back should redirect to Inventory. Actual URL: "
                        + driver.getCurrentUrl()
        );

        Assert.assertTrue(
                driver.findElement(By.id("inventory_container")).isDisplayed(),
                "The Inventory page should be displayed."
        );
    }

    // =========================
    // TEARDOWN
    // =========================

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
