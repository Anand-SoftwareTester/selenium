package pom_class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Fblogin_pf {
	WebDriver driver;
	
	
	@FindBy (id="email")WebElement fbemail;
	@FindBy (id="pass")WebElement fbpass;
	@FindBy (name="login")WebElement loginbtn;
	
	public Fblogin_pf(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setValues(String email,String password)
	{
		fbemail.sendKeys(email);
		fbpass.sendKeys(password);
		
	}
	public void login() {
		loginbtn.click();
	}

}
