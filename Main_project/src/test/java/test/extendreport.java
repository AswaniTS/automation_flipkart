package test;



import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


import pkg.LoginPage;


public class extendreport {



	WebDriver driver;
	String baseurl = "https://www.flipkart.com/";
	ExtentHtmlReporter reporter;//UI
	ExtentTest test;//test
	ExtentReports extent;
	LoginPage xtendrpt1;
	
	
	@BeforeTest
	public void beforeTest() {
		File reportsFolder = new File("./Reports");
		if(!reportsFolder.exists()) {
			reportsFolder.mkdirs();
		}
		reporter = new ExtentHtmlReporter("./Reports/myreport1.html");
		reporter.config().setDocumentTitle("Automation Test");
		reporter.config().setReportName("Functional Test");
		reporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Hostname", "localkost");
		extent.setSystemInfo("OS", "Windows 10");
		extent.setSystemInfo("Tester","abc");
		extent.setSystemInfo("Browser", "Chrome");
		
		driver =  new ChromeDriver();
	}
		
		@BeforeMethod
		public void setup() {
			driver.get(baseurl);
			xtendrpt1=new LoginPage(driver);
			
		}
		
		
		@Test(priority=0)
		public void Test1() {
		    test = extent.createTest("Test1");  // <-- initialize here
		    xtendrpt1.clicklogin("8943863076");
		}
		

		@AfterMethod
		public void afterEachTest(ITestResult result) {
			if (result.getStatus()==ITestResult.FAILURE) {
				test.log(Status.FAIL, "test failed " + result.getName());
				test.log(Status.FAIL, result.getThrowable());
			}
			else if(result.getStatus()==ITestResult.SUCCESS) {
				test.log(Status.PASS, "test passed " + result.getName());
			}
			else if(result.getStatus()==ITestResult.SKIP) {
				test.log(Status.SKIP, "test skipped " + result.getName());
			}
			extent.flush();// finalise report after each method
		}
		@AfterTest
	    public void teardown() {
	        driver.quit();
	        extent.flush(); // Finalize report once after all tests
	    }

		
		

	
}
