package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    private WebDriver driver;
    private By titleElement = By.xpath("//*[@id=\"header_container\"]/div[2]/span");
    private By checkoutButton = By.cssSelector(".btn.btn_action.btn_medium.checkout_button");

    public CheckoutPage(WebDriver driver){
        this.driver = driver;
    }

    public String checkTitle(){
        return driver.findElement(titleElement).getText();
    }

    public CheckoutDetailsPage clickCheckout(){
        driver.findElement(checkoutButton).click();
        return new CheckoutDetailsPage(driver);
    }





}
