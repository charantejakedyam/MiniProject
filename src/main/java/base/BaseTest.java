package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.DriverFactory;
import utils.PropertiesUtils;

public class BaseTest {

    public WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = DriverFactory.initDriver();
        driver.get(PropertiesUtils.getProperty("url"));
    }

    @AfterClass
    public void close() {
        if(driver != null) {        	
        	driver.quit();

        }
    }
}