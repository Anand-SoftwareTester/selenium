package testNG_package;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileupd_roboclss {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver= new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
	}
	@Test
	public void upload() throws Exception {
		WebElement uploadbtn=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
		uploadbtn.click();
		Fileupload("C:\\Users\\anand\\Downloads\\Control_statement_Questions.docx");
		
	}
	public void Fileupload(String p) throws Exception {
		StringSelection strselection=new StringSelection(p);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strselection, null);   // it shore the file path in the clip board
		
		Robot rob=new Robot();
		
		rob.delay(3000);
		
		rob.keyPress(KeyEvent.VK_CONTROL);//press ctrl
		rob.keyPress(KeyEvent.VK_V);//press v
		rob.keyRelease(KeyEvent.VK_V);//release v
		rob.keyRelease(KeyEvent.VK_CONTROL);//release ctrl
		rob.keyPress(KeyEvent.VK_ENTER);//press enter
		rob.keyPress(KeyEvent.VK_ENTER);//release enter
		
		rob.delay(3000);
		System.out.println("uploaded");
		
	} 
	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
