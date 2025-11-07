package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_prgm {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/anand/OneDrive/Desktop/Selenium_works/alert.html");
		 driver.manage().window().maximize();
	
	}
	@Test
	public void form() throws Exception {
		WebElement alertbutton=driver.findElement(By.xpath("//input[@value=\'Display alert box\']"));
		alertbutton.click();
		Thread.sleep(1500);
		Alert a=driver.switchTo().alert();//switch to alert box
		a.accept(); //ok 
		WebElement firstname=driver.findElement(By.xpath("//input[@name=\'firstname\']"));
		firstname.sendKeys("anand");
		WebElement lastname=driver.findElement(By.xpath("//input[@name=\'lastname\']"));
		lastname.sendKeys("TA");
		WebElement submit=driver.findElement(By.xpath("//input[@value=\'Submit\']"));
		submit.click();
		Thread.sleep(1500);
		System.out.println("login succesfull");
		
		
	}
	@After
	public void teardown() {
		driver.quit();
	}

}
