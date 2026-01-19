package day45;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestingApplication {
	
	WebDriver driver;
	
	@BeforeTest
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}
	
	@DataProvider(name ="loginDtad")
	public Object[][] loginDtad(){
		return new Object[][] {
			 {"admin", "wrongpass"},      // Invalid password
	            {"invalidUser", "admin123"}, // Invalid username
	            {"Admin", "admin123"}  
			
		};
	}
	
	@Test(dataProvider ="loginDtad")
	
	void Test(String username, String password) throws InterruptedException {
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(1000);
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys(password);
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		Thread.sleep(2000);
	}
	@AfterTest
	void close() {
		driver.quit();
	}
}
