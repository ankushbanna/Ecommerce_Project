package TestCases;

import Pages.CartPage;
import Pages.HomePage;
import Pages.LoginPage;
import base.BasePage;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutTest extends BasePage {
    @BeforeTest
    public void LoginTest() {
        LoginPage login = new LoginPage(driver);
        login.LoginToApp(
                prop.getProperty("Username"),
                prop.getProperty("Password")
        );
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }
    @Test
    public void AddedToCart(){
        HomePage home = new HomePage(driver);
        home.AddToCart();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        System.out.println(driver.getCurrentUrl());
    }

    @AfterTest
    public void CheckoutTest(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        CartPage cart = new CartPage(driver);
        cart.CheckoutCart(prop.getProperty("firstname"), prop.getProperty("lastname"), prop.getProperty("postal"));
        System.out.println(driver.getCurrentUrl());
    }

}
