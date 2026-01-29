package SeleniumJava;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Edgebrowser {

	WebDriver driver;
	
	//open browser
	@Test
	public void OpenBrowser() 
	{
		System.setProperty("webdriver.edge.driver", "C:\\Program Files\\OpenLogic\\lib\\edgedriver_win64\\msedgedriver.exe");
		driver= new EdgeDriver();
		driver.manage().window().maximize();
		
		
	}
	//launch application
	public void LaunchApplication()
	{
		driver.get("https://www.google.com/");
		System.out.println(driver.getTitle());
		
		
	}
	//close browser
	public void CloseBrowser()
	{
		//driver.close();
		//driver.quit();
	}
	
	
	public static void main(String[] args) {
		Edgebrowser browser=new Edgebrowser();
		browser.OpenBrowser();
		browser.LaunchApplication();
		browser.CloseBrowser();

	}

}
