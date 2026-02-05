package maven.seleniumproj;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class datadriventest {
	
	
	@Test(dataProvider="testdata")

	public void loginpage (String username,String password) {
		// TODO Auto-generated method stub
		
		WebDriver driver;
		driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.name("Email")).sendKeys(username);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		driver.quit();
	}
	
	@DataProvider(name="testdata")
	public Object[][] passdata()
	{
		
		Object [][] data=new Object[4][2];
		
		data[0][0]="admin1";
		data[0][1]="admin1";
		
		data[1][0]="admin2";
		data[1][1]="admin1";
		
		data[2][0]="";
		data[2][1]="admin1";
		
		data[3][0]="admin3";
		data[3][1]="";
		
		return data;
	}

}
