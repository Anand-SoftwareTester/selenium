package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonworks {
	ChromeDriver driver;
	@Before
	public void setup() throws Exception {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
	}
	@Test
	public void search()  throws Exception {
		WebElement searchs=driver.findElement(By.xpath("//input[contains(@id,'twotabsearchtextbox')]")) ;
		searchs.sendKeys("mobiles",Keys.ENTER);
		Thread.sleep(1000);
//		WebElement icon=driver.findElement(By.xpath("//input[contains(@id,'nav-search-submit-button')]"));
//		icon.click();
		WebElement add=driver.findElement(By.xpath("//button[contains(@id,'a-autoid-3-announce')]"));
		add.click();
		WebElement cart=driver.findElement(By.xpath("//a[contains(@id,'nav-cart')]"));
		cart.click();
		WebElement sign=driver.findElement(By.xpath("//a[contains(@class,'nav-a nav-a-2   nav-progressive-attribute')]"));
		sign.click();
		driver.navigate().back();
		
	}
	
		@After
		public void teardown() {
			driver.quit();
		}

}
