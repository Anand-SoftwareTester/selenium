package testNG_package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Ebay_implicitWait {

    ChromeDriver driver;

    @BeforeTest
    public void setup()  {
        driver = new ChromeDriver();
        driver.get("https://www.ebay.com/");
        driver.manage().window().maximize();
        
    }

    @Test
    public void Ebay()  {
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  //it is used for wait until the web element is load
        WebElement electronics = driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/a"));
        Actions act = new Actions(driver);
        act.moveToElement(electronics).perform();
   
        System.out.println("Mouse hover Done");
        WebElement smartphone = driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"));
        smartphone.click();
     
        System.out.println("Click done");
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }

}
