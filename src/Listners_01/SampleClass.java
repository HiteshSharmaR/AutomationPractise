package Listners_01;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleClass {

    @Test
    public void testOne(){
        System.out.println("I am TestOne");
    }

    @Test
    public void testThree(){
        Assert.assertEquals(5, 7);
    }

}
