package testNG_package;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Window_amzon {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		
		
	}
	@Test
	public void demoqa() {
		WebElement btn=driver.findElement(By.xpath("//*[@id=\"tabButton\"]"));
		btn.click();
		ArrayList<String>windowdetails=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(windowdetails.get(1));
		WebElement t=driver.findElement(By.xpath("//*[@id=\"sampleHeading\"]"));
		System.out.println(t.getText());
	
	}
	@AfterTest
	public void teardown() {
		//driver.close();
	}

}
