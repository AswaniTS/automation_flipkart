package pkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActionsPage {
	WebDriver driver;
	WebDriverWait wait;
	
	
//locators
	By clickLogin = By.xpath("//span[text()='Login']");
	By closeLoginPopup = By.xpath("/html/body/div[5]/div/span");
	By electronics = By.xpath("//span[text()='Electronics']");
	By mobselection = By.xpath("//a[text()='Samsung']");
	By gohome = By.xpath("//*[@id=\"container\"]/div/div[1]/div[1]/div[2]/div[1]/div/a[1]/img");
	By travelmenu = By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div/div/div[1]/div/div[1]/div/div/div/div/div/div/div/div/div[2]/a");
	By flightoptn= By.xpath("//*[@id=\"slot-list-container\"]/div/div[2]/div/div/div/div/div/div/div/div/div/div/div[1]/div/div/div/a/div/picture/img");
    By radiobtn = By.xpath("//*[@id=\"container\"]/div/div[2]/div[1]/div/div[2]/div/div[1]/div/div/label[2]/div[1]");
    By departcity = By.name("0-departcity");
    By arrivalcity = By.name("0-arrivalcity");
    By searchbtn = By.xpath("//*[@id=\"container\"]/div/div[2]/div[1]/div/div[2]/div/div[2]/form/div/button");
//constructor
	public ActionsPage(WebDriver driver) {
	this.driver =driver;
	this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));		
	}

//Actions
	public void starting() {
		wait.until(ExpectedConditions.elementToBeClickable(closeLoginPopup)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickLogin)).click();
		}

	public void mousehover() {
	    Actions act = new Actions(driver);
	    WebElement electronicsMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(electronics));
	    act.moveToElement(electronicsMenu).perform();

	    WebElement samsungLink = wait.until(ExpectedConditions.elementToBeClickable(mobselection));
	    samsungLink.click();
	}
	
	public void gotohome() {
		wait.until(ExpectedConditions.elementToBeClickable(gohome)).click();
	}
	public void bookticket() {
		driver.findElement(travelmenu).click();
		wait.until(ExpectedConditions.elementToBeClickable(flightoptn)).click();
		WebElement roundTripBtn = wait.until(
			    ExpectedConditions.elementToBeClickable(radiobtn)
			);
			roundTripBtn.click();
	}
		public void selectCities(String fromCity, String toCity) {
	        // Select departure city
	        WebElement fromInput = wait.until(ExpectedConditions.elementToBeClickable(departcity));
	        fromInput.clear();
	        fromInput.sendKeys(fromCity);
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'" + fromCity + "')]"))).click();

	        // Select arrival city
	        WebElement toInput = wait.until(ExpectedConditions.elementToBeClickable(arrivalcity));
	        toInput.clear();
	        toInput.sendKeys(toCity);
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'" + toCity + "')]"))).click();
	    }
		public void searchclick() {
		    WebElement searchButton = wait.until(ExpectedConditions.presenceOfElementLocated(searchbtn));

		    // Scroll into view to ensure it's visible
		    ((org.openqa.selenium.JavascriptExecutor) driver)
		        .executeScript("arguments[0].scrollIntoView(true);", searchButton);

		    // Use JS click to bypass overlay/styled button issues
		    ((org.openqa.selenium.JavascriptExecutor) driver)
		        .executeScript("arguments[0].click();", searchButton);
		}

	}

