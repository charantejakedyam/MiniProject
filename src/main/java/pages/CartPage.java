package pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
 
public class CartPage {
 
    WebDriver driver;
 
    By totalAmount = By.xpath("//*[@id=\"slot-list-container\"]/div/div[1]/div/div/div/div/div/div[2]/div/div[3]/div/div/div/div[1]/div/div[2]/div/div/div[2]/div[1]/div/div/div");
 
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }
 
    public String getTotalAmount() {
        return driver.findElement(totalAmount).getText();
    }
}
 