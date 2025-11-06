package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutDetailsPage {

    private WebDriver driver;
    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueButton = By.id("continue");

    public CheckoutDetailsPage(WebDriver driver){
        this.driver = driver;
    }

    public void setFirstName(String fname){
        driver.findElement(firstName).sendKeys(fname);
    }

    public void setLastName(String lname){
        driver.findElement(lastName).sendKeys(lname);
    }

    public void setPostalCode(String code){
        driver.findElement(postalCode).sendKeys(code);
    }

    public CheckoutOverviewPage clickContinue(){
        driver.findElement(continueButton).click();
        return new CheckoutOverviewPage(driver);
    }


}
