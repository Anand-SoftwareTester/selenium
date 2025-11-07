package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_contains {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void register() {
		WebElement mail=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		mail.sendKeys("a123a@rediffmail.com");
		
//		WebElement check=driver.findElement(By.xpath("//input[contains(@class,'btn_checkavail button')]"));
//		check.click();
		
		
		WebElement link=driver.findElement(By.xpath("//a[contains(text(),'Rediff Home')]"));
		link.click();

		System.out.println("mail checked");
	}
}
