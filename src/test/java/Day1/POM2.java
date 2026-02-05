package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class POM2 {
	
	@Test
	public void setfirstname1()
	{
		WebDriver driver;
		driver=new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Log in")).click();
		POM pom=new POM(driver);
		pom.setfirstnameandemail("admin","admin");
	}

}
