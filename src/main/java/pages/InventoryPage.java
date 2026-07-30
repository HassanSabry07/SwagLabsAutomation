package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object for the Swag Labs Inventory (Products) page.
 * Contains locators and methods to verify page elements after a successful login.
 */
public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By cartIcon = By.className("shopping_cart_link");
    private By inventoryItems = By.className("inventory_item");
    private By inventoryContainer = By.id("inventory_container");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Returns the title of the current page.
     */
    public String getPageTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryContainer));
        return driver.getTitle();
    }

    /**
     * Checks whether the shopping cart icon is displayed.
     */
    public boolean isCartIconDisplayed() {
        WebElement cart = wait.until(ExpectedConditions.visibilityOfElementLocated(cartIcon));
        return cart.isDisplayed();
    }

    /**
     * Returns the number of products displayed on the Inventory page.
     */
    public int getNumberOfProducts() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryContainer));
        List<WebElement> items = driver.findElements(inventoryItems);
        return items.size();
    }

    /**
     * Returns the current page URL - used to verify successful navigation to inventory.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
