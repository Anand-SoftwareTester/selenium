package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) {
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		String actualtitle=driver.getTitle();
		System.out.println(actualtitle);
	String sources=driver.getPageSource();
		String expectedtitle="Facebook";
		
		if(sources.contains(expectedtitle)){			//if(actualtitle.equalsIgnoreCase(expected title)
			System.out.println("title matched");
		}else {
			System.out.println("Not matching");
		}
		driver.quit();

	}

}
