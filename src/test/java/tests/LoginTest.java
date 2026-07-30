package tests;

import base.BaseTest;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DataDriven;

/**
 * Contains all login-related test scenarios for the Swag Labs application.
 * Test data is loaded from testData.json via the DataDriven utility class.
 */
public class LoginTest extends BaseTest {

    /**
     * Scenario 1: Verify Successful Login
     * Enter valid credentials from JSON, login, and verify redirection to the inventory page.
     */
    @Test
    public void verifySuccessfulLogin() {
        JSONObject validLogin = DataDriven.getData("validLogin");
        String username = validLogin.getString("username");
        String password = validLogin.getString("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        Assert.assertTrue(
                loginPage.getCurrentUrl().contains("/inventory.html"),
                "User was not redirected to the inventory page after a successful login."
        );
    }

    /**
     * Scenario 2: Verify Invalid Login
     * Enter invalid credentials from JSON and verify the correct error message is displayed.
     */
    @Test
    public void verifyInvalidLogin() {
        JSONObject invalidLogin = DataDriven.getData("invalidLogin");
        String username = invalidLogin.getString("username");
        String password = invalidLogin.getString("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(
                actualError.contains("Username and password do not match"),
                "Expected error message not displayed. Actual message: " + actualError
        );
    }

    /**
     * Scenario 3: Verify Login Without Password
     * Enter a valid username but leave the password empty, then verify the error message.
     */
    @Test
    public void verifyLoginWithoutPassword() {
        JSONObject noPasswordLogin = DataDriven.getData("noPasswordLogin");
        String username = noPasswordLogin.getString("username");
        String password = noPasswordLogin.getString("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(
                actualError.contains("Password is required"),
                "Expected error message not displayed. Actual message: " + actualError
        );
    }
}
