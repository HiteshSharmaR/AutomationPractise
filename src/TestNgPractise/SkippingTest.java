package TestNgPractise;

import jdk.jfr.Enabled;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class SkippingTest {

    @Test (enabled = false)
    public void test_1(){
        System.out.println("First Test");
    }


    @Test
    public void test_2(){
        System.out.println("Second Test");
    }


    @Test
    public void test_3(){
        System.out.println("Third Test");
    }


    @Test
    public void test_4(){
        System.out.println("Fourth Test");
        throw new SkipException("Skipping as test case is not completed");
    }
}
