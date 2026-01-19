package day43.pack;

import org.testng.annotations.Test;

public class AssertionsDemo {
	@Test
	void testTitle() {
		
	String exp_title="Opentcart";
		String act_title="Opentshop";
		
		
		   Assert.assertEquals(actual, expected, "Page title should match");
	   Assert.assertTrue(actual.contains("OpenCart"), "Should contain 'OpenCart'");
//		
//		if(exp_title.equals(act_title))
//		{
//			System.out.println("test passed");
//		}else {
//			System.out.println("tested falis");
//		}
		
// 		Assert.assertEquals(exp_title,act_title);
		
		
		
//		if(exp_title.equals(act_title))
//			{
//				System.out.println("test passed");
//				Assert.assertTrue(true);
//				
//			}else {
//				System.out.println("tested falis");
//				Assert.assertTrue(false);
//			}
//	}

}
}
