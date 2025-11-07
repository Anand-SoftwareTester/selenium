package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Verifytext {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();			//to maximize the browser window
		String src=driver.getPageSource();
		String expectedtext="Google";
		
		if(src.contains(expectedtext)) {
			System.out.println("text is present");
		}else {
			System.out.println("text is not present");
		}
		driver.quit();
	
	}

}
