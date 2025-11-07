package testNG_package;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepickerr {
	  ChromeDriver driver;

	    @BeforeTest
	    public void setup()
	    {
	        driver = new ChromeDriver();
	        driver.get("https://demo.automationtesting.in/Datepicker.html");
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void date() throws Exception
	    {
	        WebElement manual = driver.findElement(By.xpath("//input[@id='datepicker2']"));
	        manual.sendKeys("11/10/2025");
	        Thread.sleep(2000);
	        System.out.println("Date selected");

	        WebElement dt = driver.findElement(By.xpath("//input[@id='datepicker1']"));
	        dt.click();
	        
	        datepick("August 2026","14");
	    }

	    public void datepick(String expmonth, String expdate) throws Exception {
			
			while(true)
			{
				WebElement txt=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div"));
				String month=txt.getText();
				if(month.equalsIgnoreCase(expmonth)) 
				{
				break;	
				}
				else
				{
					WebElement arrow=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span"));
					arrow.click();  // this arrow click until the expected month
					Thread.sleep(500);
				}
			}
			List<WebElement> date = driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));

			for (WebElement d : date)
			{
			    String datetxt = d.getText();
			    if (datetxt.equals(expdate))
			    {
			        d.click();
			        Thread.sleep(2000);
			        System.out.println("Date selected");
			        break;
			    }
			}
			
		}

		@AfterTest
	    public void tearDown()
	    {
	        driver.quit();
	    }

}
