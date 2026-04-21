package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pkg.LoginPage;


public class LoginPageTest {
	WebDriver driver;
	LoginPage loginPage;


@BeforeClass
public void setup() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com");
	loginPage = new LoginPage(driver);
}

@Test(priority=0)
public void logintest() {
	loginPage.clicklogin("8943863076");
	loginPage.requestotp();
	loginPage.verifyotp();
	

	
}
}