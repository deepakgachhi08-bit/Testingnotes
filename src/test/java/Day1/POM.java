package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class POM {

	WebDriver driver;
	
	By Firstname=By.name("Email");
	By password=By.id("Password");
	
	POM(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void setfirstnameandemail(String fname,String email)
	{
		driver.findElement(Firstname).sendKeys(fname);
		driver.findElement(password).sendKeys(email);
	}
	
	
}
