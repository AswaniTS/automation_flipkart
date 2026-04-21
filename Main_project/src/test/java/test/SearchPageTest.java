package test;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pkg.SearchPage;

public class SearchPageTest {
	WebDriver driver;
	SearchPage searchPage;
	
	@BeforeClass
	public void setup() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/");
	searchPage = new SearchPage(driver);
	}
	
	@Test(priority=0)
	public void test1() throws InterruptedException{
		searchPage.closepopup();
		searchPage.searchpdt("mobile");
		searchPage.sortfilter();
		searchPage.gohome();
	}
	
	
	@DataProvider(name="excelData")
	public Object[][]getData()throws IOException{
		String path ="C:\\Users\\getra\\eclipse-workspace\\Main_project\\files\\search.xlsx";
		String sheetname= "Sheet1";		
		
		FileInputStream fis = new FileInputStream(path);
		Workbook workbook = new XSSFWorkbook(fis);
		Sheet sheet = workbook.getSheet(sheetname);
		
		int rowCount = sheet.getPhysicalNumberOfRows();
		int colCount= sheet.getRow(0).getPhysicalNumberOfCells();
		
		Object[][] data = new Object [rowCount-1][colCount];
		
		for(int i =1;i<rowCount;i++) {
			Row row = sheet.getRow(i);
			for (int j=0;j<colCount; j++) {
				Cell  cell = row.getCell(j);
				data[i-1][j]=cell.toString();
			}
		}
		workbook.close();
		fis.close();
		return data;
	}
	@Test(dataProvider="excelData", priority=4)
	public void searchtest(String search) throws InterruptedException {
		searchPage.searchpdt(search);
		searchPage.gohome();
		
	}

}
