package pkg;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    // locators
    By closeLoginPopup = By.xpath("/html/body/div[5]/div/span");
    By loginAlertClose = By.xpath("//span[contains(text(),'Login')]/ancestor::div[contains(@class,'overlay')]//button"); 
    By categoryfashion = By.xpath("//div[@id='container']//div[text()='Fashion']");
    By clickWatches = By.linkText("Watches"); 
    By logoimg = By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div[1]/div/header/div[1]/div/div/a/img");
    //By enterLocation = By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div/div/div[1]/div/div[2]/div/div/div/div/div/div/div/a/div/div[2]/div/div");
    By enterLocation = By.xpath("//div[@id='container']//a//div/div[2]");
    //By currentLocation = By.xpath("//*[@id=\"_parentCtr_\"]/div[1]/div/div/div/div/div/div[2]/div");
    By currentLocation = By.xpath("//*[@id=\"_parentCtr_\"]/div[1]/div/div/div/div/div/div[2]/div");
    By cartIcon = By.xpath("//div[@id='container']//span[text()='Cart']");
    By continueShopping = By.xpath("//*[@id=\"slot-list-container\"]/div/div[1]/div/div/div/div/div/div/div/div[2]/div/div/div/div/div[4]/div/div");
    By clickTravel = By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div/div/div[1]/div/div[1]/div/div/div/div/div/div/div/div/div[2]/a");
    By clickhotels = By.xpath("//*[@id=\"slot-list-container\"]/div/div[2]/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/a/div/picture/img");
    By clickbus = By.xpath("//*[@id=\"slot-list-container\"]/div/div[1]/div/div/div/div/div/div/div/div/div[3]/div/div/a/div/img");
    By facebookclick = By.xpath("//*[@id=\"slot-list-container\"]/div/footer/div/div[3]/div[1]/div[5]/div[4]/div[1]/a/img");
    By startselling = By.xpath("//*[@id=\"app\"]/div/div[2]/div/div/div[2]/button[2]");
    By registernow = By.xpath("//*[@id=\"app\"]/div/div[1]/div/form/footer/button/span");
    
    // constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // actions
    public void closeLoginPopup() {
        wait.until(ExpectedConditions.elementToBeClickable(closeLoginPopup)).click();
    }
    public void closeLoginAlertIfPresent() {
        try {
            WebElement alert = wait.until(ExpectedConditions.presenceOfElementLocated(loginAlertClose));
            if (alert.isDisplayed()) {
                alert.click();
            }
        } catch (Exception e) {
            
        }
    }
public void fashionclick() {
	wait.until(ExpectedConditions.elementToBeClickable(categoryfashion)).click();
}

  public void clickwatches()  {
	  wait.until(ExpectedConditions.elementToBeClickable(clickWatches)).click();
  }

public void gotohome() {
	wait.until(ExpectedConditions.elementToBeClickable(logoimg)).click();
}
	
	public void enterlocation() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(enterLocation)).click();
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(currentLocation)).click();
		Thread.sleep(2000);
	}
	public void clickcart() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
		//driver.findElement(continueShopping).click();
	}
	 

	public void takeHomePageScreenshot() throws IOException {
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(screenshot, new File("./screenshot/homepage.png"));
        System.out.println(" Homepage screenshot saved.");
    }

    public void takeCartIconScreenshot() throws IOException {
        WebElement cartElement = wait.until(ExpectedConditions.presenceOfElementLocated(cartIcon));
        File elementScreenshot = cartElement.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(elementScreenshot, new File("./screenshot/carticon.png"));
        System.out.println("Cart icon screenshot saved.");
    }
    
    public void clicktravel() throws InterruptedException {
    	wait.until(ExpectedConditions.elementToBeClickable(clickTravel)).click();
    	wait.until(ExpectedConditions.elementToBeClickable(clickhotels)).click();
    	Thread.sleep(2000);
    	wait.until(ExpectedConditions.elementToBeClickable(clickbus)).click();

    }
    
    public void clickfacebook() throws InterruptedException {
    	wait.until(ExpectedConditions.elementToBeClickable(facebookclick)).click();
    	Thread.sleep(2000);
    	driver.get("https://www.flipkart.com/");
    	Thread.sleep(2000);
    }
    
public void mousehover() throws InterruptedException {
	
	Actions act = new Actions(driver);
	act.moveToElement(driver.findElement(By.linkText("More"))).perform();
	// click after Hover 
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Become a Seller"))).click();
			
			wait.until(ExpectedConditions.elementToBeClickable(startselling)).click();
			wait.until(ExpectedConditions.elementToBeClickable(registernow)).click();


	
	}

   
}