package test;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pkg.HomePage;

public class HomePageTest {
		WebDriver driver;
		HomePage homePage;
		
@BeforeClass
		public void setup() {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.flipkart.com/");
			homePage = new HomePage(driver);
			
			
			}
@Test(priority=0)
	public void productcategoryclick() throws InterruptedException {
	homePage.closeLoginPopup();
	homePage.closeLoginAlertIfPresent(); 
	homePage.fashionclick();
	
	homePage.clickwatches();
	homePage.gotohome();
	}
@Test(priority=1)
	public void location() throws InterruptedException {
	homePage.enterlocation();
	}
@Test(priority=2)
	public void checklinks() throws InterruptedException {
	homePage.clickcart();
	homePage.gotohome();
	}
@Test(priority=3)
public void screenshot() throws IOException {
	homePage.takeHomePageScreenshot();
	homePage.takeCartIconScreenshot();
}

@Test(priority=4)
public void trvelclick() throws InterruptedException {
	homePage.clicktravel();
	homePage.gotohome();
}

@Test(priority=5)
public void socialclick() throws InterruptedException {
	homePage.clickfacebook();
}

@Test(priority=6)
public void mousehover() throws InterruptedException {
	homePage.mousehover();
}

}
