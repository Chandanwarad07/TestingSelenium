package day42;

import org.testng.annotations.Test;

public class FristTestCase {
	
	@Test(priority=1)
	void openapp() {
		System.out.println("Opening application");
	}
	@Test(priority=2)
	void login() {
	System.out.println("login to application");
	}
	
	@Test(priority=3)
	void loginout() {
		System.out.println("login out Application");
	}
	

}



