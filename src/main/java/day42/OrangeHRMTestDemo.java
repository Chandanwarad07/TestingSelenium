package day42;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//open application 
//test logo presence
//login
//close
import org.testng.annotations.Test;

public class OrangeHRMTestDemo {
	
	WebDriver driver ;
	
  @Test(priority=1)
  void openapp() {
	  
	  driver = new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.manage().window().maximize();
	  
  }
  @Test(priority=2)
  void testLogo() throws InterruptedException {
	  Thread.sleep(1000);
boolean Status =  driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
System.out.println("Image Display:"+Status);
	  
  }
  @Test(priority=3)
  void testLogin() {
	  driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	  driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
	  driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
  }
  @Test(priority=4)
  void TestLogout() {
  
  driver.quit();
}
}
