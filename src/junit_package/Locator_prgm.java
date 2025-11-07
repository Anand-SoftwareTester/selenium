package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator_prgm {
	
	ChromeDriver driver;
	@Before
	public void setup() {
	driver=new ChromeDriver();
	 driver.get("https://www.facebook.com/");
	 driver.manage().window().maximize();
	}
	@Test
	public void login() {
		System.out.println("login form");
		driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
		driver.findElement(By.name("pass")).sendKeys("qwerty@123");
		driver.findElement(By.name("login")).click();
		
	}
	
}
