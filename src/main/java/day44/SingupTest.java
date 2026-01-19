package day44;
import org.testng.annotations.Test;

public class SingupTest {
	
	
//	Regression testing 
	@Test(priority=1,groups= {"Regression"})
	void singupbyemail() {
		System.out.println("this is singup by email");
	}
	
	@Test(priority=2,groups= {"Regression"})
	void singupbyfacebook() {
		System.out.println("this is singup by facebook");
	}
	
	@Test(priority=3,groups= {"Regression"})
	void singupbytwitter() {
		System.out.println("this is singup by twitter");
	}


}
