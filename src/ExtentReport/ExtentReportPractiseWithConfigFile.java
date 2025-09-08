package ExtentReport;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class ExtentReportPractiseWithConfigFile {

    @Test
    public void testForXML() throws IOException {
        final File CONF = new File("src/ExtentReport/ConfigFile.XML");
        ExtentSparkReporter spark = new ExtentSparkReporter("target/spark/ReportXMlFile.html");
        spark.loadXMLConfig(CONF);
        ExtentReports extent = new ExtentReports();
        ExtentTest loginTest =  extent.createTest("Testing login functionality");
        loginTest.info("Redirect to login page");
        loginTest.info("Add data in user field");
        loginTest.info("Add data in password field");
        loginTest.fail("Test failed");
        System.out.println("Config file exists: " + CONF.exists());
        ExtentTest test = extent.createTest("My Test");
        test.pass("Step 1 Passed");
        test.fail("Step 2 Failed");
        extent.flush();
    }
}
