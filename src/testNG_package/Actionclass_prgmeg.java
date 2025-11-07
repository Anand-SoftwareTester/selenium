package testNG_package;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actionclass_prgmeg {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		
	}
	@Test
	public void right() throws Exception {
		WebElement rightbtn=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		Actions act=new Actions(driver);
		act.contextClick(rightbtn);
		act.perform();
		System.out.println("right click is okay");
		Thread.sleep(1500);
		WebElement edit=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]/span"));	
		edit.click();
		Thread.sleep(1500);
		Alert a=driver.switchTo().alert();
		a.accept();
		Thread.sleep(1500);
		WebElement doubleclk=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		act.doubleClick(doubleclk);
		act.perform();
		Thread.sleep(3000);
		a=driver.switchTo().alert();
		a.accept();
		Thread.sleep(1500);
		System.out.println("double click is okay");
	}
	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
