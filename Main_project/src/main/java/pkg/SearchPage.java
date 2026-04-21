package pkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {
	WebDriver driver;
	WebDriverWait wait;
	
	//locators
	By closeLoginPopup = By.xpath("/html/body/div[5]/div/span");
	By searchBar = By.xpath("//*[@id=\"container\"]//form//input\r\n");
	By PriceLH = By.xpath("//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div[1]/div/div/div[2]/div[3]");
	By ClickBrand = By.xpath("//*[@id=\"container\"]/div/div[3]/div/div[1]/div/div[1]/div/section[2]/div[2]/div[1]/div[3]/div/label/div[1]");
	By selRam = By.xpath("//*[@id=\"container\"]/div/div[3]/div/div[1]/div/div[1]/div/section[3]/div[2]/div/div[3]/div/label/div[1]");
	By clearFilter = By.xpath("//*[@id=\"container\"]/div/div[3]/div/div[1]/div/div[1]/div/section[1]/div[1]/div[2]/span");
	By goHome = By.xpath("//*[@id=\"container\"]/div/div[1]/div[1]/div[2]/div[1]/div/a[1]/img");
	
	
	//constructor
	public SearchPage(WebDriver driver) {
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void closepopup() {
		wait.until(ExpectedConditions.elementToBeClickable(closeLoginPopup)).click();
	}
	public void searchpdt(String pdt1) throws InterruptedException {
        driver.findElement(searchBar).sendKeys(pdt1, Keys.ENTER);
        Thread.sleep(3000);
	}
	public void sortfilter() throws InterruptedException {
		driver.findElement(PriceLH).click();
        Thread.sleep(2000);
        driver.findElement(ClickBrand).click();
        Thread.sleep(2000);
        driver.findElement(selRam).click();
        Thread.sleep(3000);
        driver.findElement(clearFilter).click();
        
	}
	public void gohome() throws InterruptedException {
		Thread.sleep(3000);
        driver.findElement(goHome).click();
	}
}
