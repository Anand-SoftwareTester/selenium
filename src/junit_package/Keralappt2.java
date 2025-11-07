package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralappt2 {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		 driver.manage().window().maximize();
		 
			 
		 }
	@Test
	 public void login() {
		
	//	driver.findElement(By.id("ulogin")).sendKeys("qwerty@gmail.com");
		
		WebElement username=driver.findElement(By.id("ulogin"));
		username.sendKeys("qwerty@gmail.com");
		
	//	driver.findElement(By.id("upass")).sendKeys("qwerty@123");
		
		WebElement password=driver.findElement(By.id("upass"));
		password.sendKeys("qwerty@123");
		
	//driver.findElement(By.id("sub_logbtn")).click();
																																																																																																																																																																																																																																																																																																																																																																																																																																									
		WebElement loginbtn=driver.findElement(By.id("sub_logbtn"));
		loginbtn.click();
		
		System.out.println("login successfull");
	}
	@After
	public void teardown() {
		driver.quit();
	}
}
