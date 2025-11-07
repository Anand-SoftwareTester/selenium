package assignment_pkgs;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class date_trivago {
	EdgeDriver driver;
	@BeforeTest
	public void setup() {
		driver = new EdgeDriver();
		driver.get("https://www.trivago.in/");
		driver.manage().window().maximize();
		
	}
	 @Test
	    public void date() throws Exception
	    {
	       WebElement selbtn=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div[2]/div/div/fieldset/button/span/span[2]/span[2]"));
	       selbtn.click();
	        
	        
	        datepick("September 2026","13");
	    }

	    public void datepick(String expmonth, String expdate) throws Exception {
			
			while(true)
			{
				WebElement txt=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div/div/div/div/h3"));
				String month=txt.getText();
				if(month.equalsIgnoreCase(expmonth)) 
				{
				break;	
				}
				else
				{
					WebElement arrow=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div/div/button[2]/span"));
					arrow.click();  // this arrow click until the expected month
					Thread.sleep(500);
				}
				
			}
			
			List<WebElement> date = driver.findElements(By.xpath("//button[@data-testid='valid-calendar-day-2026-09-13']//time\r\n"));
			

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
