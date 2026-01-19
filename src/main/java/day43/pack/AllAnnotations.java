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

public class AllAnnotations {

    @BeforeSuite
    void beforeSuite() {
        System.out.println("This is before suite.....");
    }

    @AfterSuite
    void afterSuite() {
        System.out.println("This is after suite.....");
    }

    @BeforeTest
    void beforeTest() {
        System.out.println("This is before test method.....");
    }

    @AfterTest
    void afterTest() {
        System.out.println("This is after test method.....");
    }

    @BeforeClass
    void beforeClass() {
        System.out.println("This is before class method.....");
    }

    @AfterClass
    void afterClass() {
        System.out.println("This is after class method.....");
    }

    @BeforeMethod
    void beforeMethod() {
        System.out.println("This is before method.....");
    }

    @AfterMethod
    void afterMethod() {
        System.out.println("This is after method.....");
    }

    @Test
    void test1() {
        System.out.println("This is Test Method1.....");
    }

    @Test
    void test2() {
        System.out.println("This is Test Method2.....");
    }
}
