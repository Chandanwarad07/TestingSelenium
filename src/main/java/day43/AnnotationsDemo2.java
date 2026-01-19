package day43;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

//1)Login-->@BeforeClass
//2)Serach-->@Test
//3)advance search-->@Test
//4)logout-->AfterClass

public class AnnotationsDemo2 {
	
	WebDriver driver;
	@BeforeClass
	void login() {
		
		
		System.out.println("This is login application");
	}
	@AfterClass
	void Logout() {
		
		
		System.out.println("this is logout of application");
	}
	@Test(priority=1)
	void search() {
		
		System.out.println("serach webelement here");
		
	}
	@Test(priority=2)
	void  advacedsearch() {
		
		System.out.println("Serach more webemenet here");
		
	}

}
