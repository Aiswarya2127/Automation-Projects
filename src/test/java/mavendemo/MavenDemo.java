package mavendemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MavenDemo {
WebDriver driver;

@BeforeTest
public void browserSetUp() {
    //ChromeDriver initialization
	driver = new ChromeDriver(); 
	driver.manage().window().maximize();
}

	@Test()
	public void qaBrains() {
	driver.get("https://qabrains.com/practice-site");
    }
   
    @Test
    public void ekart() {
    driver.get("https://www.ekartlogistics.com/");
   
    }
    
    @AfterTest
    public void closeBrowser() {
    	driver.quit();

}
}
