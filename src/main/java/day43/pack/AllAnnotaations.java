package day43.pack;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AllAnnotaations {

    // Suite-level annotations
    @BeforeSuite
    void beforeSuite() {
        System.out.println("this is Beforesuite method");
    }

    @AfterSuite
    void afterSuite() {
        System.out.println("this is Aftersuite method");
    }

    // Test-level annotations
    @BeforeTest
    void beforeTest() {
        System.out.println("this is BeforeTest method....");
    }

    @AfterTest
    void afterTest() {
        System.out.println("this is AfterTest method.....");
    }

    // Test methods (like c1, c2, c3)
    @Test
    void abc() {
        System.out.println("this is abc from c1");
    }

    @Test
    void xyz() {
        System.out.println("this is xyz from c2");
    }

    @Test
    void pqr() {
        System.out.println("this is pqr from c3");
    }
}
