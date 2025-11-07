package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertsite_prgm {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
	}
	@Test
	public void alertsite() throws Exception {
		WebElement alertbutton=driver.findElement(By.xpath("//button[@class='btn btn-danger']"));
		alertbutton.click();
		Thread.sleep(1500);
		Alert a=driver.switchTo().alert();
		a.accept(); 
		WebElement secbutton=driver.findElement(By.xpath("//a[contains(text(),'Alert with OK & Cancel')]"));
		secbutton.click();
		WebElement thirdbutton=driver.findElement(By.xpath("//button[@class='btn btn-primary']"));
		thirdbutton.click();
		Thread.sleep(1500);
		Alert b=driver.switchTo().alert();
		b.dismiss();
		WebElement forbutton=driver.findElement(By.xpath("//a[contains(text(),'Alert with Textbox')]"));
		forbutton.click();
		WebElement fivebutton=driver.findElement(By.xpath("//button[@class='btn btn-info']"));
		fivebutton.click();
		Thread.sleep(1500);
		Alert c=driver.switchTo().alert();
		c.sendKeys("Anand");
		c.accept();
		Thread.sleep(1500);
	}
@After
public void teardown() {
	driver.quit();
}
}
