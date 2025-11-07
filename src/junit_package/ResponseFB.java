package junit_package;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseFB {
	ChromeDriver driver;

	@Before
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}

	@Test
	public void login() {
		List<WebElement>li=driver.findElements(By.tagName("a")); // findElements use for multiple elements and tag name locator is used for  locate that specific tag
		int linkcount=li.size();
		System.out.println("Number of links available : "+linkcount);
		if(linkcount==30) {
			System.out.println("matches");
		}else {
			System.out.println("not matched");
		}
		
		for(WebElement e : li) 
		{
			String link = e.getDomAttribute("href");  //<a href="www.facebook.com">	
			//String linktext=e.getText();
			//System.out.println(link+"-----"+linktext);
			verify(link);
		
			
		}
		

	}
	private void verify(String link) {
		 try 
		 {
		        URI ob = new URI(link);
		        HttpURLConnection con = (HttpURLConnection) ob.toURL().openConnection();
		        if (con.getResponseCode() == 200)
		        {
		            System.out.println("success response code is 200-----" + link);
		        } 
		        else if (con.getResponseCode() == 404) 
		        {
		            System.out.println("Broken link response code is 404-----" + link);
		        }
		    }
		 	catch (Exception e) {
		        System.out.println(e.getMessage());
		    }
		}
		
	@After
	public void teardown() {
			driver.quit();
		}
}
