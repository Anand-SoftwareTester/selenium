package pom_test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pom_class.Fblogin_pf;



public class FbloginpfTest {
	WebDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void loginfb() {
		Fblogin_pf ob=new Fblogin_pf(driver);
		ob.setValues("qwert@gmail.com", "abc123");
		ob.login();
	}

}
