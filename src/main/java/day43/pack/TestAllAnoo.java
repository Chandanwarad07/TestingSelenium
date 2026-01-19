package day43.pack;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestAllAnoo {

	@BeforeSuite
	void BS() {
		System.out.println("testing before suite");
	}
	
	
	@AfterSuite
	void AS() {
		System.out.println("testing after suite");
	}
	@BeforeTest
	void BT() {
		System.out.println("before test");
	}
	
	@AfterTest
	void AT() {
		System.out.println("After test");
	}
	@BeforeClass
	void BC() {
		System.out.println("before class");
	}
	
	@AfterClass
	void AC() {
		System.out.println("After class");
	}
	
	@BeforeMethod
	void BM() {
		System.out.println("Before Method test");
	}
	
	@AfterMethod
	void AM() {
		System.out.println("After Method test");
	}
	@Test
	void T1() {
		System.out.println("test1");
	}
	
	@Test
	void T2() {
		System.out.println("test2");
	}
	
}
