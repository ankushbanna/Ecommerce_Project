package TestCases;

import Pages.LoginPage;
import base.BasePage;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BasePage {

    @Test
    public void LoginTest(){
        LoginPage login  = new LoginPage(driver);
        login.LoginToApp(
                prop.getProperty("Username"),
                prop.getProperty("Password")
                );
        
    }
}
