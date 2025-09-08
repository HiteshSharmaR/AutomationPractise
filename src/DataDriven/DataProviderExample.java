package DataDriven;

import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

import java.lang.reflect.Method;

public class DataProviderExample {

    @DataProvider(name = "method")
    public static Object[][] getScenarioData(Method method){
        String testCase = method.getName();
        if("Scenario1".equals(testCase)){
            return new Object[][]{{"Scenario_1"}};
        }

        else if("Scenario2".equals(testCase)){
            return new Object[][]{{"Scenario_2"}};
        }

        else if("Scenario3".equals(testCase)){
            return new Object[][]{{"Scenario_3"}};
        }

        else{
        return new Object[][]{{"Scenario not matched"}};
        }
    }

    @DataProvider(name = "Context")
    public static Object[][] getScenarioTestType(ITestContext context){
        String testCase = context.getName();
        if("Integration".equals(testCase)){
            return new Object[][]{{"Integration_Test"}};
        }

        else if("Acceptance".equals(testCase)) {
            return new Object[][]{{"Acceptance_TEst"}};
        }

        else if("Smoke".equals(testCase)){
            return new Object[][]{{"Smoke_Test"}};
        }

        else{
            return new Object[][]{{"Scenario not matched"}};
        }
    }
}
