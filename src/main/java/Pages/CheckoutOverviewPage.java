package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutOverviewPage {

    private WebDriver driver;
    private By titleElement = By.className("title");
    private By paymentInfo = By.className("summary_value_label");
    private By shippingInfo = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[2]/div[4]");
    private By priceTotal = By.className("summary_subtotal_label");
    private By tax = By.className("summary_tax_label");
    private By total = By.className("summary_total_label");


    public CheckoutOverviewPage(WebDriver driver){
        this.driver = driver;
    }

    public String checkTitle(){
        return driver.findElement(titleElement).getText();
    }

    public String checkPaymentInfo(){
        return driver.findElement(paymentInfo).getText();
    }

    public String checkShippingInfo(){
        return driver.findElement(shippingInfo).getText();
    }

    public String checkPriceTotal(){
        return driver.findElement(priceTotal).getText();
    }

    public String checkTax(){
        return driver.findElement(tax).getText();
    }

    public String checkTotal(){
        return driver.findElement(total).getText();
    }


}
