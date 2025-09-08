package TestNgPractise;

import org.testng.annotations.Test;

public class PriorityCase {

    @Test
    public void testOne(){
        System.out.println("Test One");
    }

    @Test(priority = -1)
    public void testTwo(){
        System.out.println("Test Two");
    }

    @Test(priority = 1)
    public void testThree(){
        System.out.println("Test Three");
    }

    @Test(priority = 2)
    public void testFour(){
        System.out.println("Test Four");
    }
}
