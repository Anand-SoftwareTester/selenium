
package assignment_pkgs;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Swag_labsprgm {
	  EdgeDriver driver;

	    @BeforeTest
	    public void setup()  {
	        driver = new EdgeDriver();
	        driver.get("https://www.saucedemo.com/");
	        driver.manage().window().maximize();
	        
	    }
	    @Test(priority = 1)
	    public void test() throws Exception {
			FileInputStream f=new FileInputStream("C:\\Users\\anand\\OneDrive\\Desktop\\Selenium_works\\Excel\\newswag.xlsx");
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
				
				driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys(username);
				driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
				Thread.sleep(1000);
				driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
				
			}
			
		}
	    @Test(priority = 2)
	    public void sort() throws Exception  {
	    	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	    	WebElement sort=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select"));
			Select se=new Select(sort);
			se.selectByVisibleText("Price (low to high)");
			Thread.sleep(1000);
			 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"add-to-cart-sauce-labs-onesie\"]"))).click();
			 System.out.println("added to cart");
			WebElement cart=driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a"));
			cart.click();
			Thread.sleep(1000);
			 System.out.println("cart shown");
			 WebElement check=driver.findElement(By.xpath("//*[@id=\"checkout\"]"));
			check.click();
			
			
			WebElement fname=driver.findElement(By.xpath("//*[@id=\"first-name\"]"));
			fname.sendKeys("Anand");
			System.out.println("first name is ok");
			
			
			WebElement lname=driver.findElement(By.xpath("//*[@id=\"last-name\"]"));
			lname.sendKeys("T A");
			System.out.println("last name is ok");
			
			
			WebElement postnm=driver.findElement(By.xpath("//*[@id=\"postal-code\"]"));
			postnm.sendKeys("123456");
			System.out.println("postal code is ok");
			Thread.sleep(1000);
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"continue\"]"))).click();
			// WebElement continu=driver.findElement(By.xpath("//*[@id=\"continue\"]"));
			//continu.click();
			//Thread.sleep(1000);
			
			 WebElement finish=driver.findElement(By.xpath("//*[@id=\"finish\"]"));
			finish.click();
			Thread.sleep(1000);
			
			File s1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(s1, new File("C:\\Users\\anand\\OneDrive\\Desktop\\Selenium_works\\Screenshot\\swagslabs.png"));
			
			WebElement home=driver.findElement(By.xpath("//*[@id=\"back-to-products\"]"));
			home.click();
			Thread.sleep(1000);
			
			WebElement menu=driver.findElement(By.xpath("//*[@id=\"react-burger-menu-btn\"]"));
			menu.click();
			Thread.sleep(1000);
			
			WebElement logout=driver.findElement(By.xpath("//*[@id=\"logout_sidebar_link\"]"));
			logout.click();
			Thread.sleep(1000);
				 
//			WebElement title=driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]"));
//			String head=title.getText();
//			System.out.println("This is the title of this = "+head);
			System.out.println(driver.getTitle()+"is the title of the this site");
	    }
	   
	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
