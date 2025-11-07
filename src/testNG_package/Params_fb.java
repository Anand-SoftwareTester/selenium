package testNG_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Params_fb 
{
	ChromeDriver driver;
	@BeforeTest
	public void setup() 
	{
		driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	@Parameters({"username","password"})
	public void login(String username,String password) throws Exception 
	{
		WebElement un=driver.findElement(By.xpath("//input[@id='email']"));
		un.sendKeys(username);
		WebElement pass=driver.findElement(By.xpath("//input[@id='pass']"));
		pass.sendKeys(password);
		WebElement loginbtn=driver.findElement(By.xpath("//button[@name='login']"));
		loginbtn.click();
		Thread.sleep(1500);
		System.out.println(" login function is passed");
		
	}
	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
