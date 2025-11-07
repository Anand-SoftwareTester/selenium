package pom_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Fbloginpage {
	WebDriver driver;
	
	//object repository without using page factory
	By fbemail=By.id("email");
	By fbpass=By.id("pass");
	By loginbtn=By.name("login");
	
	//constructor
	public Fbloginpage(WebDriver driver) {
		this.driver=driver;  //browser details will pass into instance variable
	}
	
	public void setvalues(String email,String password) {
		driver.findElement(fbemail).sendKeys(email);
		driver.findElement(fbpass).sendKeys(password);
		
	}
	public void login()
	{
		driver.findElement(loginbtn).click();
	}

}
