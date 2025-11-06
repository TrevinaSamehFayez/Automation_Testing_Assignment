package AddandRemoveFromCart;

import Base.BaseTests;
import Pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddandRemoveFromCartTests extends BaseTests {
    InventoryPage inventoryPage;

    @Test
    public void testAddandRemoveFromCart(){
        loginPage.setUsername("standard_user");
        loginPage.setPassword("secret_sauce");
        inventoryPage = loginPage.clickLoginButton();

        Assert.assertEquals(inventoryPage.checkAddToCart(), "Remove");
        Assert.assertEquals(inventoryPage.checkCartIconNumber(), "1");

        Assert.assertEquals(inventoryPage.checkRemoveFromCart(), "Add to cart");
        Assert.assertEquals(inventoryPage.checkCartIconNumber(), "");
    }
}
