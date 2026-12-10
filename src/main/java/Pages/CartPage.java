package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class CartPage {
    protected WebDriver driver;
    //constructer
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }
    //locators
    By checkout = By.id("checkout");
    By firstname =By.id("first-name");
    By lastname =By.id("last-name");
    By postalcode =By.id("postal-code");
    By clkcnt = By.id("continue");
    By finish = By.id("finish");
    By ordered = By.xpath("//h2[@class='complete-header']");

    //actions
    public void Checkout() {
        driver.findElement(checkout).click();
    }
    public void FirstName(String firstname) {
        driver.findElement(this.firstname).sendKeys(firstname);
    }
    public void LastName(String lastname) {
        driver.findElement(this.lastname).sendKeys(lastname);
    }
    public void PostalCode(String postal) {
        driver.findElement(postalcode).sendKeys(postal);
    }
    public void Continue() {
        driver.findElement(clkcnt).click();
    }
    public void Finish(){
        driver.findElement(finish).click();
    }
    public void Ordered() {
        System.out.println(driver.findElement(ordered).getText());
    }

    //helper method
    public void CheckoutCart(String firstname, String lastname, String postal) {
        Checkout();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        FirstName(firstname);
        LastName(lastname);
        PostalCode(postal);
        Continue();
        Finish();
        Ordered();
    }
}
