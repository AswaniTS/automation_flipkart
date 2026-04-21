package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pkg.CartPage;
import pkg.LoginPage;
import pkg.SearchPage;

public class CartPageTest {
    WebDriver driver;
    CartPage cartPage;
    SearchPage searchPage;
    LoginPage loginPage;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        cartPage = new CartPage(driver);
        searchPage = new SearchPage(driver);
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 0)
    public void addProductToCart() throws InterruptedException {
        searchPage.closepopup(); // close initial login popup
        searchPage.searchpdt("Heartly Premium Watermelon Seeds"); // search product
        cartPage.addProduct(); // add to cart
        
    }
    @Test(priority=1)
    public void placeorder() throws InterruptedException {
    	cartPage.goToCart();   // navigate to cart
        cartPage.selectQuantity(3);
        cartPage.placeorder();
        cartPage.entermnum("8943863076");
        cartPage.verifyotp();
        cartPage.continueorder();
        
    }
    
    @Test(priority=2)
    public void checkout() throws InterruptedException {
    	cartPage.ccorder();
    	
    	cartPage.checkout("1234 5678 9012 3454", "02/12", "456");
        
    }
    
}