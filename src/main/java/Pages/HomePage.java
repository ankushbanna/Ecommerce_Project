package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    protected WebDriver driver;
    //constructer
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    //Locator
    By Backpack = By.id("add-to-cart-sauce-labs-backpack");
    By BikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    By TShirt = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    By CartBtn = By.className("shopping_cart_link");

    //actions
    public void backpack() {
        driver.findElement(Backpack).click();
    }
    public void bikeLight() {
        driver.findElement(BikeLight).click();
    }
    public void tShirt() {
        driver.findElement(TShirt).click();
    }
    public void cartBtn() {
        driver.findElement(CartBtn).click();
    }

    //HelperMethod
    public void AddToCart(){
        backpack();
        bikeLight();
        tShirt();
        cartBtn();
    }

}
