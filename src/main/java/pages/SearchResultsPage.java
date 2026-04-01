package pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
 
public class SearchResultsPage {
 
    WebDriver driver;
 
    By firstProduct = By.xpath("(//a[contains(@href,'/p/')])[1]");
    By secondProduct = By.xpath("(//a[contains(@href,'/p/')])[2]");
 
    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }
 
    public void clickFirstProduct() {
        driver.findElement(firstProduct).click();
    }
    
    public void clickSecondProduct() {
    	driver.findElement(secondProduct).click();
    }
}
 