package day45;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class ParamTest {
	
	WebDriver driver;

	@BeforeTest
    @Parameters({"browser", "url"})
    void setup(String br, String url) throws InterruptedException {
        // Initialize browser based on parameter
        if (br.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (br.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (br.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Browser not supported: " + br);
        }
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(1000);
	}
	@Test(priority=1)
	void testLogo() {
		
	boolean status =driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
	Assert.assertEquals(status, true);
	}
	@Test(priority=2)
	void testTitle() {
		 String title = driver.getTitle();
		    System.out.println("Page title: " + title);
		    Assert.assertTrue(title.contains("OrangeHRM"), "Title mismatch");
	}
	
	@Test(priority=3)
	void testURL() {
		 String url = driver.getCurrentUrl();
	        System.out.println("Current URL: " + url);
	        Assert.assertEquals(url, "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
//	@Test(priority=4)
//	void testEmail() {
//		
//	}
	@AfterTest
	void close() {
		driver.quit();
	}
}
