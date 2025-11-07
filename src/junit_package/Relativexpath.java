package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relativexpath {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();		
	}
	@Test
	public void login() {
		System.out.println("login page");
    	WebElement username=driver.findElement(By.xpath("//input[@id='email']"));
    	username.sendKeys("qwerty@gmail.com");
    	
    	WebElement password=driver.findElement(By.xpath("//input[@id='pass']"));
    	password.sendKeys("qwerty@123");
		
    	WebElement loginbutton=driver.findElement(By.xpath("//button[@name='login']"));
    	loginbutton.click();
    	System.out.println("login successfull");
	}
	@After
	public void teardown() {
		driver.quit();
	}

}
