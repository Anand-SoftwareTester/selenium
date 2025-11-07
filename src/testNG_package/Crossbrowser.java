package testNG_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Crossbrowser {

	WebDriver driver;

	@Parameters("browser")
	@BeforeTest
	public void setup(String browser) {
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			System.out.println("Chromedriver loaded");
		}
		else {
			driver = new EdgeDriver();
			System.out.println("Edge browser loaded");
		}

	}

	@Test
	public void display() {
		driver.get("https://www.facebook.com/");

	}

	@AfterTest
	public void teardown() {
		driver.quit();
	}
}
