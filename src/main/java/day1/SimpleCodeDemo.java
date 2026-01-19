package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SimpleCodeDemo {
	
	WebDriver driver;
	 @BeforeMethod
	 public void openBrowser() {
		driver  = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
	}
	@Test
	void Login() {
		String ecpectedTitle = "Google";
		String actualTitle = driver.getTitle();
		Assert.assertEquals(actualTitle, ecpectedTitle,"Title did not match!");
		
	}
	@Test
	void Logout() {
		driver.quit();
		
	}
	
	

}
