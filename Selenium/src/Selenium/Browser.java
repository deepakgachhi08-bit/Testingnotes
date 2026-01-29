package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;



public class Browser {
	
	static WebDriver driver;
	
	
	//open browser
	@Test
	public void OpenBrowser () {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\GachhiDe\\eclipse-workspace\\Selenium\\driver\\chromedriver.exe");
		//driver=new EdgeDriver();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	//launch the application
	@Test
	public void Search()
	{
		driver.get("https://www.w3schools.com/");
		driver.getTitle();
			}
	//close browser
	@Test
	public void CloseBrowser() 
	{
		driver.quit();
	}
	
	
	public static void main(String[] args) {
		
		
		Browser browser=new Browser();
		browser.OpenBrowser();
		browser.Search();
		//browser.CloseBrowser();
		//driver.close();


	}


}

