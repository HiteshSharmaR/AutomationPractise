package TestNgPractise;

import org.testng.annotations.*;

public class AnnotationsHierarchy {

    @BeforeSuite
    public void Test1(){
        System.out.println("Before Suit");
    }

    @BeforeClass
    public void Test3(){
        System.out.println("BeforeClass");
    }

    @BeforeMethod
    public void Test4(){
        System.out.println("Before Method");
    }

    @BeforeTest
    public void Test5(){
        System.out.println("Before Test");
    }

    @Test
    public void Test6(){
        System.out.println("Test Method");
    }

    @AfterTest
    public void Test7(){
        System.out.println("After Test");
    }

    @AfterMethod
    public void Test8(){
        System.out.println("After Method");
    }

    @AfterClass
    public void Test9(){
        System.out.println("After Class");
    }

    @AfterSuite
    public void Test2() {
        System.out.println("After Suite");
    }
}
