package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkavailability {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void dispolay() {
		
		
		WebElement check=driver.findElement(By.xpath("//input[@class='btn_checkavail button']"));
		String expectedtext="Check availability";
		String actualtext=check.getDomAttribute("value");
		System.out.println(actualtext);
		
		if(expectedtext.equals(actualtext)) {
			System.out.println("true");
			
			
		}else {
			System.out.println("false");
		}
	}
	@After
	public void teardown() {
		driver.quit();
	}
	}
