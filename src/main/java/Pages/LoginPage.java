package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    protected WebDriver driver;
    //Locator
    By username = By.id("user-name");
    By password = By.id("password");
    By loginBtn = By.id("login-button");


    //Constructer
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    //PageAction
    public void Username(String Username){
        driver.findElement(username).sendKeys(Username);
    }
    public void Password(String Password){
        driver.findElement(password).sendKeys(Password);
    }
    public void Login(){
        driver.findElement(loginBtn).click();
    }

    //HelperMethod
    public void LoginToApp(String Username, String Password){
        Username(Username);
        Password(Password);
        Login();
    }

}
