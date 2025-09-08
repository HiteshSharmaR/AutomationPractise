package TestNgPractise;

import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class HardAssert {
    Assertion hardAssertion = new Assertion();
    @Test
    public void test_1(){
        System.out.println("Test 1");
    }
    @Test
    public void test_2(){
        System.out.println("Test 2");
        hardAssertion.assertEquals(12,11);
    }
    @Test
    public void test_3(){
        hardAssertion.assertNotEquals("Test_3","Test_3","Test case failed___");
        System.out.println("Test 3");
    }
    @Test
    public void test_4(){
        System.out.println("Test 4");
    }
}
