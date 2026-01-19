package day45;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;



public class DataLogin {
    WebDriver driver;
    
    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    
    // ✅ DataProvider returning multiple sets of login credentials
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"Admin", "admin123"},      // valid credentials
            {"admin", "wrongpass"},     // invalid password
            {"invalidUser", "admin123"} // invalid username
        };
    }

    // ✅ Test method using DataProvider
    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password) {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        
        driver.findElement(By.name("username")).clear();
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).clear();
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        try {
            // If Dashboard visible → login success
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[normalize-space()='Dashboard']")));
            boolean status = driver.findElement(By.xpath("//h6[normalize-space()='Dashboard']")).isDisplayed();
            Assert.assertTrue(status, "Login successful");
            System.out.println("✅ Login successful for user: " + username);
        } catch (Exception e) {
            // If Dashboard not found → login failed
            System.out.println("❌ Login failed for user: " + username);
            Assert.fail("Login failed for credentials: " + username + " / " + password);
        }
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
