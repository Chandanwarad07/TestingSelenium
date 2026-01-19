package com.example.tests;

import org.testng.annotations.Test;
import org.testng.Assert;

public class TestClass {
    
    @Test(priority = 1)
    public void testMethod1() {
        System.out.println("Executing Test Method 1");
        Assert.assertTrue(true, "Test Method 1 should pass");
    }
    
    @Test(priority = 2)
    public void testMethod2() {
        System.out.println("Executing Test Method 2");
        Assert.assertEquals(10, 10, "Test Method 2 should pass");
    }
    
    @Test(priority = 3)
    public void testMethod3() {
        System.out.println("Executing Test Method 3");
        Assert.fail("Test Method 3 intentionally failing");
    }
    
    @Test(priority = 4, dependsOnMethods = "testMethod3")
    public void testMethod4() {
        System.out.println("Executing Test Method 4 - This is skipped due to dependency");
    }
}