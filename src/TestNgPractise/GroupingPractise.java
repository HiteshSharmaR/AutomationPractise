package TestNgPractise;

import org.testng.annotations.Test;

public class GroupingPractise {

    @Test(groups = "Regression")
    public void testOne(){
        System.out.println("Test_1");
    }

    @Test(groups = "Regression")
    public void testTwo(){
        System.out.println("Test_2");
    }

    @Test(groups ={ "Sanity","Regression"})
    public void testThree(){
        System.out.println("Test_3");
    }

    @Test(groups = "smoke")
    public void testFour(){
        System.out.println("Test_4");
    }

    @Test(groups = "Sanity")
    public void testFive(){
        System.out.println("Test_5");
    }
}
