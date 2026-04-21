package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pkg.ActionsPage;

public class ActionsTest {
	WebDriver driver;
	ActionsPage extraacts;

	
	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		extraacts= new ActionsPage(driver);
	}
	
	@Test(priority=0)
	public void mousehover() throws InterruptedException {
		extraacts.starting();
		extraacts.mousehover();
		Thread.sleep(3000);
		extraacts.gotohome();
	}
	
	@Test(priority=1)
	public void booktkts() {
		extraacts.bookticket();
		extraacts.selectCities("Kochi", "Chennai");
		extraacts.searchclick();
	}
}
