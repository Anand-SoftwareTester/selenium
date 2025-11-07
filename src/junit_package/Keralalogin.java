package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralalogin {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		 driver.manage().window().maximize();
		 
			 
		 }
	@Test
	 public void login() {
		driver.findElement(By.id("ulogin")).sendKeys("qwerty@gmail.com");
		driver.findElement(By.id("upass")).sendKeys("qwerty@123");
		driver.findElement(By.id("sub_logbtn")).click();
		System.out.println("login form");
	}
	@After
	public void teardown() {
		driver.quit();
	}

}
