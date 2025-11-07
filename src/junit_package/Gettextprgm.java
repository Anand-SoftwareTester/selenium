package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Gettextprgm {
	ChromeDriver driver;
	@Before
	public void mthd1() {
		 driver=new ChromeDriver();
		 driver.get("https://www.facebook.com/");
		 driver.manage().window().maximize();
	}
	@Test
	public void display() {
		WebElement heading=driver.findElement(By.xpath("//*[@id=\"content\"]/div/div/div/div[1]/h2"));
		String h2=heading.getText();
		System.out.println(h2);
	
	}
	

}
