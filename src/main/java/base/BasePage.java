package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

public class BasePage {
    protected WebDriver driver;
    protected Properties prop;

    @BeforeTest
    public void OpenUrl() throws Exception{
        prop = new Properties();
        FileInputStream fis = new FileInputStream("src/main/Resources/config.properties");
        prop.load(fis);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(prop.getProperty("url"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }



    @AfterTest
    public void CloseBrowser(){
        driver.quit();
    }
}
