package pkg;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    // Locators
   // By productTitle = By.xpath("//a[contains(text(),'Heartly Premium Watermelon Seeds')]");
    By productTitle = By.xpath("//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div[2]/div/div[1]/div/a[2]");
    By addToCartBtn = By.xpath("//*[@id=\"slot-list-container\"]/div/div[2]/div/div/div/div[1]/div/div[2]/div/div[17]/div/div/div/div/div/div/div/div/div/div/div[1]/div/div/div/div[1]/div");
    By gotoCart = By.xpath("//a//span[text()='Cart']");
    By loginPopupClose = By.xpath("//button[contains(text(),'✕')]"); // Flipkart login popup close
    By qtyDropdown = By.xpath("//*[@id=\"slot-list-container\"]/div/div[1]/div/div/div/div/div/div[1]/div/div[2]/div/div/div/div/div/div/div[1]/div[1]/div[2]/div/div/div[1]/div/div/div[2]/div"); 
    By qtyOption3 = By.xpath("//div[contains(text(),'3')]");
    By placeOrder= By.xpath("//*[@id=\"slot-list-container\"]/div/div[1]/div/div/div/div/div/div[2]/div/div[3]/div/div/div/div[1]/div/div[1]/div/div");
    By enterNo= By.xpath("//*[@id=\"1\"]");
    By continueBtn = By.xpath("//*[@id=\"msite-bottomsheet\"]/div/div[3]/div/button");
    By verifyBtn = By.xpath("//*[@id=\"msite-bottomsheet\"]/div/div[2]/div/button");
    By ordercontinueBtn= By.xpath("//*[@id=\"slot-list-container\"]/div/div[1]/div/div/div/div/div/div[2]/div/div[2]/div/div/div/div[1]/div/div[1]/div/div");
    By ccorder = By.xpath("//*[@id=\"container\"]/div[2]/div/div/section[1]/div/div/div/section/div/div[2]/div[1]/div");
    By cardclick= By.xpath("//*[@id=\"container\"]/div[2]/div/div/section[1]/div/div/div/section/div/div[1]/div[1]/div");
    By entercardNum = By.xpath("//*[@id=\"cards\"]/div/div[1]/div");
    By entervalidThru = By.xpath("//*[@id=\"cards\"]/div/div[2]/div[1]/input");
    By entercvv= By.xpath("//*[@id=\"cvv-input\"]");
    By payBtn= By.xpath("//*[@id=\"cards\"]/div/button");
    
    
    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


    // Add product to cart
    public void addProduct() {
        // Click product link
        wait.until(ExpectedConditions.elementToBeClickable(productTitle)).click();

        // Switch to product tab if needed
        for (String windowHandle : driver.getWindowHandles()) {
            driver.switchTo().window(windowHandle);
        }
        try {
            WebElement popup = wait.until(ExpectedConditions.presenceOfElementLocated(loginPopupClose));
            popup.click();
            System.out.println("Popup closed.");
        } catch (Exception ignored) {
            // No popup
        }

        // Wait for Add to Cart button
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));

        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);

        // Try normal click first
        try {
            wait.until(ExpectedConditions.elementToBeClickable(button)).click();
            System.out.println("Product added to cart successfully.");
        } catch (Exception e) {
            // Fallback JS click
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
            System.out.println("Add to Cart");
        }
    }

    // Go to Cart
    public void goToCart() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(gotoCart)).click();
        System.out.println("Navigated to cart.");                
    }
    public void selectQuantity(int qty) {
        // Open dropdown
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(qtyDropdown));
        dropdown.click();

        // Select option
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[contains(text(),'" + qty + "')]")));
        option.click();

        System.out.println("Quantity set to " + qty);
    }

    public void placeorder() {
    	wait.until(ExpectedConditions.elementToBeClickable(placeOrder)).click();
}
    public void entermnum(String mnum) {
    	wait.until(ExpectedConditions.elementToBeClickable(enterNo)).sendKeys(mnum);
    	wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
}
    public void verifyotp() {
    	wait.until(ExpectedConditions.elementToBeClickable(verifyBtn)).click();
    }

    public void continueorder() throws InterruptedException {
    	wait.until(ExpectedConditions.elementToBeClickable(ordercontinueBtn)).click();
    	Thread.sleep(2000);
    }
    
    public void checkout(String cardnum, String validity, String cvv) {
        // Switch into iframe if present
    	wait.until(ExpectedConditions.elementToBeClickable(cardclick)).click();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
            By.xpath("//iframe[contains(@name,'card')]")));

        // Fill card details
        wait.until(ExpectedConditions.elementToBeClickable(entercardNum)).sendKeys(cardnum);
        wait.until(ExpectedConditions.elementToBeClickable(entervalidThru)).sendKeys(validity);
        wait.until(ExpectedConditions.elementToBeClickable(entercvv)).sendKeys(cvv);

        // Submit payment
        wait.until(ExpectedConditions.elementToBeClickable(payBtn)).click();

        // Back to default content
        driver.switchTo().defaultContent();
    }
public void ccorder() {
    wait.until(ExpectedConditions.elementToBeClickable(ccorder)).click();

}

}