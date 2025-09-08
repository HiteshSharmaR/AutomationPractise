package DataDriven;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class DataProviderExamplePractice {

    @Test
    @Parameters ("DataProvider1")
    public void Test1(String DataProvider1){
        System.out.println("Data provider 1"+DataProvider1);
    }

    @Test
    @Parameters({"data1","data2"})
     public void Test2(String data1, String data2){
        System.out.println("Data provider 1"+data1+"Data provider 2"+data2);
     }
}
