package maven.seleniumproj;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class crossbrow {
	
		WebDriver driver;
		@Test
		@Parameters("browser1")
		public void loginpage(String browsername)
		{
			if(browsername.equalsIgnoreCase("chrome"))
			{
				driver=new ChromeDriver();
			}
			else if(browsername.equalsIgnoreCase("edge"))
			{
				driver=new EdgeDriver();
			}
	
		
		
		//driver=new ChromeDriver();
		//driver.get("https://www.google.com/");
		//driver.manage().window().maximize();
		}}
	
	


