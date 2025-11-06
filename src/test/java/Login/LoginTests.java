package Login;

import Base.BaseTests;
import Pages.InventoryPage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class LoginTests extends BaseTests {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {"standard_user", "secret_sauce", "valid login"},
                {"locked_out_user", "secret_sauce", "locked out user"},
                {"standard_user", "ssaauuccee", "invalid credentials"},
                {"", "secret_sauce", "empty username"},
                {"standard_user", "", "empty password"}
        };
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, String expectedResult) {
        loginPage.setUsername(username);
        loginPage.setPassword(password);
        InventoryPage inventoryPage = loginPage.clickLoginButton();

        switch (expectedResult) {
            case "valid login":
                assertEquals(inventoryPage.checkTitle(), "Products", "Title is incorrect!");
                break;

            case "locked out user":
                assertEquals(loginPage.getErrorMessage(), "Epic sadface: Sorry, this user has been locked out.");
                break;

            case "invalid credentials":
                assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");
                break;

            case "empty username":
                assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");
                break;

            case "empty password":
                assertEquals(loginPage.getErrorMessage(), "Epic sadface: Password is required");
                break;
        }
    }
}

