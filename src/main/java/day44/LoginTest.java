package day44;
import org.testng.annotations.Test;
public class LoginTest {

	
//	Sanity groups testing
	
	
	@Test(priority=1,groups= {"Sanity"})
	void loginByEmail() {
		System.out.println("this is login by email");
	}
	
	@Test(priority=2,groups= {"Sanity"})
	void loginByfacebook() {
		System.out.println("this is login by facebook");
	}
	
	@Test(priority=3,groups= {"Sanity"})
	void loginBytwitter() {
		System.out.println("this is login by twitter");
	}
}
