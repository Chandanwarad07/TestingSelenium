package day46;

import org.testng.Assert;
import org.testng.annotations.Test;

public class MyTest {
	
	
	@Test
	void testPass() 
	{
		System.out.println("test case passed");
	}
	
	void testFail()
	{
		System.out.println("test case failed");
		Assert.fail();
	}

}
