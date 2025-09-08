package Listners_01;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class DemoListenerClass implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("TestStarted");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("TestPassed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("TestFailed");
    }


}
