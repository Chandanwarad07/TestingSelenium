package day43.pack;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class c3 {
	
	@Test
	void pqr() {
		
		
		System.out.println("this is pqr from c3");
	}
	
	
	@BeforeSuite
	void as() {
		System.out.println("this is Beforesuite method");
		
	}
	
	@AfterSuite
	void ass() {
		
		
		System.out.println("this is Aftersuite method");
	}
}
