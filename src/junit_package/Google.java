package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google {
	ChromeDriver  driver;

	@Before
	public  void setup() {
		 driver=new ChromeDriver();
		 driver.get("https://www.google.com/");
		 driver.manage().window().maximize();
		
	}
	@Test
	public void titleveri() {
		String actualtitle=driver.getTitle();
		System.out.println(actualtitle);
		String expectedtitle="Google";
		
		if(expectedtitle.equals(actualtitle)) {
			System.out.println("pass");
			
			
		}else {
			System.out.println("fail");
		}
		
	}
	@After
	public void teardown() {
		driver.quit();
	}
	
}
