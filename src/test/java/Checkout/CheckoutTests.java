package Checkout;

import Base.BaseTests;
import Pages.CheckoutDetailsPage;
import Pages.CheckoutOverviewPage;
import Pages.CheckoutPage;
import Pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTests {

    @Test
    public void testCheckout(){

        loginPage.setUsername("standard_user");
        loginPage.setPassword("secret_sauce");
        InventoryPage inventoryPage = loginPage.clickLoginButton();

        inventoryPage.checkAddToCart();
        CheckoutPage checkout = inventoryPage.clickCartIcon();

        Assert.assertEquals(checkout.checkTitle(), "Your Cart");

        CheckoutDetailsPage details = checkout.clickCheckout();
        details.setFirstName("Trevina");
        details.setLastName("Sameh");
        details.setPostalCode("11731");
        CheckoutOverviewPage overview =  details.clickContinue();

        Assert.assertEquals(overview.checkTitle(), "Checkout: Overview");

        Assert.assertEquals(overview.checkPaymentInfo(), "SauceCard #31337");
        Assert.assertEquals(overview.checkShippingInfo(), "Free Pony Express Delivery!");
        Assert.assertEquals(overview.checkPriceTotal(), "Item total: $29.99");
        Assert.assertEquals(overview.checkTax(), "Tax: $2.40");
        Assert.assertEquals(overview.checkTotal(), "Total: $32.39");




    }
}
