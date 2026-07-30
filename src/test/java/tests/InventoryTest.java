package tests;

import base.BaseTest;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.DataDriven;

/**
 * Contains tests to verify Inventory page elements after a successful login.
 */
public class InventoryTest extends BaseTest {

    /**
     * Scenario 4: Verify Inventory Page Elements After Login
     * Login successfully, then verify:
     *  - Page title is "Swag Labs"
     *  - Cart icon is displayed
     *  - There are 6 products displayed
     */
    @Test
    public void verifyInventoryPageElements() {
        JSONObject validLogin = DataDriven.getData("validLogin");
        String username = validLogin.getString("username");
        String password = validLogin.getString("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        InventoryPage inventoryPage = new InventoryPage(driver);

        Assert.assertEquals(
                inventoryPage.getPageTitle(),
                "Swag Labs",
                "Page title does not match expected value."
        );

        Assert.assertTrue(
                inventoryPage.isCartIconDisplayed(),
                "Cart icon is not displayed on the inventory page."
        );

        Assert.assertEquals(
                inventoryPage.getNumberOfProducts(),
                6,
                "Number of products displayed does not match expected value."
        );
    }
}
