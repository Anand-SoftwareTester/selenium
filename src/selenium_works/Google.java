package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		String actualtitle=driver.getTitle();	//retrieve the page title
		System.out.println(actualtitle);
		String expectedtitle="google";
		
		
		//driver.close();  //to closes  the  current browser
		driver.quit();

	}

}
