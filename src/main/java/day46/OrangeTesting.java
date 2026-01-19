package day46;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class OrangeTesting {
	
	WebDriver driver;
	@BeforeClass
	void Opent() {
		 driver = new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 driver.manage().window().maximize();
		
	}
	 @DataProvider(name = "loginData",indices= {0,2})
	public Object[][] logindata() {
		 return new Object[][] {
//		 {"Admin", "admin123"},      // valid credentials
         {"admin", "wrongpass"},     // invalid password
         {"invalidUser", "admin123"} ,
         {"Admin", "admin123"}, // invalid username
	 };
		
	}
	 
	 @Test(dataProvider = "loginData")
	  public void testLogin(String username, String password) throws InterruptedException {
		 
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 Thread.sleep(2000);
		 driver.findElement(By.name("username")).clear();
	        driver.findElement(By.name("username")).sendKeys(username);
	        driver.findElement(By.name("password")).clear();
	        driver.findElement(By.name("password")).sendKeys(password);
	        driver.findElement(By.xpath("//button[@type='submit']")).click();

	 }
	@AfterTest
    void AT() {
    	driver.quit();
    }
}

