package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class InventoryPage {

    private WebDriver driver;
    private By titleElement = By.className("title");
    private By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    private By removeFromCartButton = By.id("remove-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver){
        this.driver = driver;
    }

    public String checkTitle(){

        return driver.findElement(titleElement).getText();
    }

    public String checkAddToCart(){
        driver.findElement(addToCartButton).click();
        return driver.findElement(removeFromCartButton).getText();
    }

    public String checkRemoveFromCart(){
        driver.findElement(removeFromCartButton).click();
        return driver.findElement(addToCartButton).getText();
    }

    public String checkCartIconNumber(){
        return driver.findElement(cartIcon).getText();
    }

    public CheckoutPage clickCartIcon(){
        driver.findElement(cartIcon).click();
        return new CheckoutPage(driver);

    }


}
