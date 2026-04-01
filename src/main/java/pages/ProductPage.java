package pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;
 
import java.util.ArrayList;
 
public class ProductPage {
 
    WebDriver driver;
    WaitUtils wait;
 
    By addToCartBtn = By.xpath("//div[text()='Add to cart']");
    By goToCartBtn = By.xpath("//div[text()='Go to cart']");
 
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }
 
    public void switchToNewTab() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
    }
 
    public void addToCart() {
    	try {
    		
    		 wait.waitForElementClickable(addToCartBtn).click();
    	}
    	catch(Exception e)
    	{
    		 wait.waitForElementClickable(addToCartBtn).click();
    	}
    	
    	
       
    }
    public void goToCart() {
    	try {
    		
    		 wait.waitForElementClickable(goToCartBtn).click();
    	}
    	catch(Exception e)
    	{
    		 wait.waitForElementClickable(goToCartBtn).click();
    	}
    }
    
    public void switchToOriginalTab() {
    	ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
    	driver.switchTo().window(tabs.get(0));
    }

}