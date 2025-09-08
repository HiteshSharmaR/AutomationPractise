package TestNgPractise;

import org.testng.annotations.Test;

public class DependenciesOfMethods {

    @Test
    public void Start() {
        System.out.println("Test Start");
    }

    @Test(dependsOnMethods = "Start")
    public void InIt() {
        System.out.println("Test InIt");
    }

    @Test(dependsOnMethods = "InIt")
    public void Process() {
        System.out.println("Test InIt");
    }

    @Test(dependsOnMethods = "Process")
    public void Complete() {
        System.out.println("Test Complete");
    }
}