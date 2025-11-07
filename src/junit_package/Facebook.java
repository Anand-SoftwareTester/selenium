package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
	ChromeDriver driver;
	@Before
	public void mthd1() {
		 driver=new ChromeDriver();
		 driver.get("https://www.facebook.com/");
		 driver.manage().window().maximize();
	}
	@Test
	public void mthd2() {
		String actualtitle=driver.getTitle();
		System.out.println(actualtitle);
		String expectedtitle="Facebook";
		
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
