package day44;
import org.testng.annotations.Test;

public class PaymentTests {
//Functional testing and it come in  both (sanity ,regression test under (functional))
	
	
	@Test(priority=1,groups= {"Sanity","Regression","Functional"})
	void paymentinRupess() {
		System.out.println("payment in Rupess.......");
	}
	
	@Test(priority=2,groups= {"Functional"})
	void paymentinDoller() {
		System.out.println("payment in doller......");
	}
	
}
