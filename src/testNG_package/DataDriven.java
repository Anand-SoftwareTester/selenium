package testNG_package;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DataDriven {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	@Test
	public void test() throws Exception {
		FileInputStream f=new FileInputStream("C:\\Users\\anand\\OneDrive\\Desktop\\Selenium_works\\Excel\\logindetails1.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);
		XSSFSheet sh = wb.getSheet("login");
		int rowcount=sh.getLastRowNum();
		
		for(int i=1;i<=rowcount;i++) 
		{
			String username=sh.getRow(i).getCell(0).getStringCellValue();
			String password =sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("username = "+username);
			System.out.println("password = "+password);
			
			driver.navigate().refresh();
			
			driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys(username);
			driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
			Thread.sleep(1000);
			driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
			
		
			
			String expectedurl="https://practicetestautomation.com/logged-in-successfully/";
			String actualurl=driver.getCurrentUrl(); 
			
//			if(expectedurl.equals(actualurl)) {
//				System.out.println("login success");
//			}else {
//				System.out.println("login failed");
//			}
			XSSFCell cell = sh.getRow(i).createCell(2);

			if (expectedurl.equals(actualurl)) 
			{
			    System.out.println("Login Successful");
			    cell.setCellValue("pass");
			}
			else
			{
			    System.out.println("Login Failed");
			    cell.setCellValue("fail");
			}

			FileOutputStream outputStream = new FileOutputStream("C:\\Users\\anand\\OneDrive\\Desktop\\Selenium_works\\Excel\\logindetails1.xlsx");
			wb.write(outputStream);

		}
	}
	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
