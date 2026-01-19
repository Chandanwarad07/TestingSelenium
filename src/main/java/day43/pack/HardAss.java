package day43.pack;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAss {
	
	@Test
	void test() {
//		Assert.assertEquals("xyz1", "xyz2");
		
		Assert.assertEquals("123", 123);
	}

}
