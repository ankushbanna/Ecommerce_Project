package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SignUpInfoPage {
    private WebDriver driver;


    //Locators
    private By loginbutton = By.xpath("//a[text()=' Signup / Login']");
    private By EnterName = By.xpath("//input[@name='name']");
    private By EnterEmail = By.xpath("//input[@data-qa='signup-email']");
    private By signupbutton = By.xpath("//button[text()='Signup']");
    private By Title = By.xpath("//*[@value='Mr']");
    private By EPassword = By.xpath("//*[@id='password']");
    private By DOBday = By.xpath("//select[@name='days']");
    private By DOBmonth = By.xpath("//select[@name='months']");
    private By DOByear = By.xpath("//select[@name='years']");
    private By FirstName = By.xpath("//input[@name='first_name']");
    private By LastName = By.xpath("//input[@name='last_name']");
    private By CompanyName = By.xpath("//input[@name='company']");
    private By EAddress1 = By.xpath("//input[@id='address1']");
    private By EAddress2 = By.xpath("//input[@id='address2']");
    private By CountryName = By.xpath("//select[@id='country']");
    private By StateName = By.xpath("//input[@id='state']");
    private By CityName = By.xpath("//input[@id='city']");
    private By ZipCode = By.xpath("//input[@id='zipcode']");
    private By EContact = By.xpath("//input[@id='mobile_number']");
    private By CreateButton = By.xpath("//button[text()='Create Account']");


    //constructor
    public void clickLoginButton(){
        driver.findElement(loginbutton).click();
    }
    public void enternewname(String name){
        driver.findElement(EnterName).sendKeys(name);
    }
    public void enteryourEmail(String email){
        driver.findElement(EnterEmail).sendKeys(email);
    }
    public void clicksignupbutton(){
        driver.findElement(signupbutton).click();
    }
    public SignUpInfoPage(WebDriver driver){
        this.driver = driver;
    }

    //page actions
    public void Gettitle(){
        driver.findElement(Title).click();
    }
    public void GetPassword(String Password){
        driver.findElement(EPassword).sendKeys(Password);
    }
    public Void SelectDay(){
        Select select = new Select(driver.findElement(DOBday));
        select.selectByVisibleText("15");
        return null;
    }
    public void SelectMonth(){
        Select select = new Select(driver.findElement(DOBmonth));
        select.selectByVisibleText("July");
    }
    public void SelectYar(){
        Select select = new Select(driver.findElement(DOByear));
        select.selectByVisibleText("2004");
    }
    public void GetFirstName(String Firstname){
        driver.findElement(FirstName).sendKeys(Firstname);
    }
    public void GetLastName(String Lastname){
        driver.findElement(LastName).sendKeys(Lastname);
    }
    public void GetCompanyName(String Companyname){
        driver.findElement(CompanyName).sendKeys(Companyname);
    }
    public void GetAddress1(String Address1){
        driver.findElement(EAddress1).sendKeys(Address1);
    }
    public void GetAddress2(String Address2){
        driver.findElement(EAddress2).sendKeys(Address2);
    }
    public void GetCountryName(){
        Select select = new Select(driver.findElement(CountryName));
        select.selectByVisibleText("India");
    }
    public void GetStateName(String State){
        driver.findElement(StateName).sendKeys(State);
    }
    public void GetCityName(String City){
        driver.findElement(CityName).sendKeys(City);
    }
    public void GetZIPCode(String Zipcode){
        driver.findElement(ZipCode).sendKeys(Zipcode);
    }
    public void GetContact(String Contact){
        driver.findElement(EContact).sendKeys(Contact);
    }
    public void CreateAccount(){
        driver.findElement(CreateButton).click();
    }


    //Helper
    public void SignUpCredentials(String name, String email,String Password, String Firstname, String Lastname, String Companyname, String Address1, String Address2, String State, String City, String Zipcode, String Contact){
        clickLoginButton();
        enternewname(name);
        enteryourEmail(email);
        clicksignupbutton();
        Gettitle();
        GetPassword(Password);
        SelectDay();
        SelectMonth();
        SelectYar();
        GetFirstName(Firstname);
        GetLastName(Lastname);
        GetCompanyName(Companyname);
        GetAddress1(Address1);
        GetAddress2(Address2);
        GetCountryName();
        GetStateName(State);
        GetCityName(City);
        GetZIPCode(Zipcode);
        GetContact(Contact);
        CreateAccount();
    }






}
