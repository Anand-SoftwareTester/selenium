package testNG_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileupload_sndkys {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();
	}
	@Test
	public void upload() {
		WebElement textbox=driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]"));
		textbox.sendKeys("C:\\Users\\anand\\Downloads\\java_questions.pdf");
		System.out.println("uploaded");
		
	}
	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
