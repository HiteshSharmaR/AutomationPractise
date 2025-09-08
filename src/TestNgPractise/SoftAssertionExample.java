package TestNgPractise;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionExample {

    SoftAssert softAssert = new SoftAssert();
    @Test
    public void test_1(){
        System.out.println("Test 1");
        softAssert.assertEquals(12,32);
        System.out.println("Printing after soft assertions");
    }
    @Test
    public void test_2(){
        System.out.println("Test 2");
        softAssert.assertEquals("Test2","Test2");
    }
    @Test
    public void test_3(){
        System.out.println("Test 3");
        softAssert.assertEquals(23,54,"Test case fail");
    }
    @Test
    public void test_4(){
        System.out.println("Test 4");
        softAssert.assertEquals("Test4","Test5","Test case failed");
    }

    @AfterTest
    public void afterTestMethod(){
        softAssert.assertAll();
    }
}
