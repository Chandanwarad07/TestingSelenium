package day43;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

//1) Login --->@BeforeMethod
//2) Serach --->@Test
//3) Logout --->AfterMethod
//4)Login 
//5) Advanaced search ----@Test
//6)Logout


public class AnnotationsDemo1 {
	@BeforeTest
	void Login() {
		System.out.println("this is login");
	}
	@Test(priority=1)
	void search() {
		System.out.println("this is search");
	}
	@Test(priority=2)
	void advacedsearch() {
		System.out.println("thid is advacedsearch ");
	}
	@AfterMethod
	void logout() {
		System.out.println("this is logout");
	}

}
