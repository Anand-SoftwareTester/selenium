package testNG_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Loginvalidation {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	@Test
	public void login() throws Exception {
		WebElement username=driver.findElement(By.xpath("//*[@id=\"username\"]"));
		username.sendKeys("student");
		WebElement password=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		password.sendKeys("Password123");
		WebElement btn=driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		btn.click();
		System.out.println("Login successfully");
		String expectedurl="https://practicetestautomation.com/logged-in-successfully/";
		String actualurl=driver.getCurrentUrl();  //getcurrenturl is used for grt ht url which is in current 
		System.out.println(actualurl);
		
		if(actualurl.equals(expectedurl)) {
			System.out.println("login success");
		}else {
			System.out.println("login failed");
		}
	
	}
	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
