package ExtentReport;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.annotations.Test;

import java.io.IOException;

public class ExtentReportPractise {

    @Test
    public void ExtentReport1() {

        ExtentSparkReporter spark = new ExtentSparkReporter("MyFirstReport.html").filter().statusFilter().as(new Status[] {Status.FAIL}).apply();
        try {
            spark.loadXMLConfig("src/ExtentReport/ConfigFile.XML"); // Load XML file
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);

        spark.config().setTheme(Theme.DARK);

        ExtentTest loginTest =  extent.createTest("Testing login functionality");
        loginTest.info("Redirect to login page");
        loginTest.info("Add data in user field");
        loginTest.info("Add data in password field");
        loginTest.pass("Test passed");

        ExtentTest homepageTest =  extent.createTest("Testing homepage functionality");
        homepageTest.info("Redirect to login page");
        homepageTest.info("Add data in user field");
        homepageTest.info("Add data in password field");
        homepageTest.fail("Test failed");

        ExtentTest AddToCart =  extent.createTest("Testing homepage functionality");
        AddToCart.info("Redirect to login page");
        AddToCart.info("Add data in user field");
        AddToCart.info("Add data in password field");
        AddToCart.pass("Test Passed");

        ExtentTest Purchased =  extent.createTest("Testing homepage functionality");
        Purchased.info("Redirect to login page");
        Purchased.info("Add data in user field");
        Purchased.info("Add data in password field");
        Purchased.fail("Test failed");

        extent.flush();
    }
}
