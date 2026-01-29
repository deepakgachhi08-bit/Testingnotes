package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import java.time.Duration;

public class koalatest {
	
	public static WebDriver driver;
	
	@Test
	public void openBrowser () {
	 System.setProperty("webdriver.chrome.driver","C:\\Users\\GachhiDe\\eclipse-workspace\\Selenium\\driver\\chromedriver.exe");
	 driver=new ChromeDriver();
	 driver.manage().window().maximize(); 
	}
	
	@Test
    public void search () {
    driver.get("https://fe-demo.mmro.rrp.demo.u-lo.net/");
    driver.getTitle();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
    }
	
	@Test
    public void login () {
    	WebElement uName=driver.findElement(By.xpath("//*[@id='username']"));
    	WebElement pwd=driver.findElement(By.xpath("//*[@id='password']"));
    	WebElement loginbtn=driver.findElement(By.xpath("//*[@type='submit']"));
    	
    	uName.sendKeys("Test@unisys.com");
    	pwd.sendKeys("Password-00");
    	loginbtn.click();
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
   	    wait.until(ExpectedConditions.visibilityOf(uName));
    }
	
   /* @Test
	public void logout () {
		
		WebElement logout=driver.findElement(By.xpath("//*div[class='flex flex-col items-center justify-center w-8 h-8 p-1 rounded-full ring-2 ring-white text-white text-xs font-bold']//*button[@id='radix-:r0:'"));
		//WebElement logoutbtn=driver.findElement(By.xpath("//*button[@id='radix-:r0:'"));
		if(logout.isDisplayed()) {
			logout.click();
	}}*/
	
	@Test
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
	    koalatest browser=new koalatest();
        browser.openBrowser();
        browser.search();
        browser.login();
        //browser.logout();
        
        
	}

}
