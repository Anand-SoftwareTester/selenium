package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class krlpptrelative {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	@Test
	public void login() {
		WebElement username=driver.findElement(By.xpath("//input[@id='ulogin']"));
		username.sendKeys("qwerty@1234");
		WebElement password=driver.findElement(By.xpath("//input[@id='upass']"));
		password.sendKeys("qwert@123");
		WebElement loginbutton=driver.findElement(By.xpath("//input[@id='sub_logbtn']"));
		loginbutton.click();
		System.out.println("login successfull");
		
	}
@After
public void teardown() {
	driver.quit(); 
}
}
