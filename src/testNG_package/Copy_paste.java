package testNG_package;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Copy_paste {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void reg() throws Exception {
		WebElement firstname=driver.findElement(By.xpath("//input[contains(@placeholder,'Enter your full name')]"));
		firstname.sendKeys("qwerty");
		
		Actions act=new Actions(driver);
		act.keyDown(firstname,Keys.CONTROL).sendKeys("a");  //keys.control(); is for pressing ctrl button
		act.keyUp(Keys.CONTROL);    // for realease the ctrl key
		act.keyDown(firstname,Keys.CONTROL).sendKeys("c");  //for ctrl + c
		act.keyUp(Keys.CONTROL);
		
		WebElement mail=driver.findElement(By.xpath("//input[contains(@placeholder,'Enter Rediffmail ID')]"));
		act.keyDown(mail,Keys.CONTROL).sendKeys("v");
		act.keyUp(Keys.CONTROL);
		act.perform();
		Thread.sleep(1500);
		System.out.println("successfull");
	}
	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
