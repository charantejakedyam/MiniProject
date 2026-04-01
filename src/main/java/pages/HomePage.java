package pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;
 
public class HomePage {
 
    WebDriver driver;
    WaitUtils wait;
 
    By searchBox = By.name("q");

 
    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }
 
   
 
    public void searchProduct(String product) {
        wait.waitForElementVisible(searchBox).sendKeys(product);
        driver.findElement(searchBox).submit();
    }
}
 