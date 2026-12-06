package TestCases;

import Pages.SignUpInfoPage;
import base.BaseTest;
import org.testng.annotations.Test;

import java.io.IOException;

public class SignUpTest1 extends BaseTest {
    @Test
    public void SignUpINFOTest() throws IOException {
        SignUpInfoPage signupinfopage = new SignUpInfoPage(driver);

        //read credentials
        signupinfopage.SignUpCredentials(prop.getProperty("name"),prop.getProperty("email"),prop.getProperty("Password"),prop.getProperty("Firstname"),prop.getProperty("Lastname"),prop.getProperty("Companyname"),prop.getProperty("Address1"),prop.getProperty("Address2"),prop.getProperty("State"),prop.getProperty("City"),prop.getProperty("Zipcode"),prop.getProperty("Contact"));
    }
}
