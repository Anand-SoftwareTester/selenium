package testNG_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileupld_AutoIT {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver= new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
	}
	@Test
	public void upload() throws Exception {
		WebElement uploadbtn=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
		uploadbtn.click(); 
		Thread.sleep(3000);
		Runtime.getRuntime().exec("\"C:\\Users\\anand\\OneDrive\\Desktop\\Selenium_works\\AutoIT\\Fileupload_autoit.exe\"");
		Thread.sleep(3000);
	}

}
