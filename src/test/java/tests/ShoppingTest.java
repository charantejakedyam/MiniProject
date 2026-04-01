package tests;
 
import base.BaseTest;
import org.testng.annotations.Test;
import pages.*;
 
public class ShoppingTest extends BaseTest {
 
    @Test
    public void testShoppingFlow() throws InterruptedException {
 
        HomePage home = new HomePage(driver);
        SearchResultsPage results = new SearchResultsPage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);
 
        // Search
        home.searchProduct("Home appliances");
 
        // First product
        results.clickFirstProduct();
 
        // Switch tab
        product.switchToNewTab();
 
        // Add to cart
        product.addToCart();
 
        Thread.sleep(3000);
        
        product.goToCart();
        
        Thread.sleep(3000);
        
        
 
        String amount1 = cart.getTotalAmount();
        System.out.println("Initial Amount: " + amount1);
 
        // Navigate back
        driver.navigate().back();
        driver.navigate().back();
        driver.navigate().back();


        
        Thread.sleep(2000);
 
        // Add another item
        results.clickSecondProduct();
        product.switchToNewTab();
        product.addToCart();
       
        Thread.sleep(3000);
        
        product.goToCart();
        
        Thread.sleep(3000);
 
        String amount2 = cart.getTotalAmount();
        System.out.println("Final Amount: " + amount2);
        
        
    }
}
 