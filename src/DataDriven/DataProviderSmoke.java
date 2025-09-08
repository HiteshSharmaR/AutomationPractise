package DataDriven;

import org.testng.annotations.Test;

public class DataProviderSmoke {

    @Test(dataProvider = "method", dataProviderClass = DataProviderExample.class)
    public void Scenario1(String Data){
        System.out.println(Data);
    }

    @Test(dataProvider = "method", dataProviderClass = DataProviderExample.class)
    public void Scenario2(String Data){
        System.out.println(Data);
    }

    @Test(dataProvider = "method", dataProviderClass = DataProviderExample.class)
    public void Scenario3(String Data){
        System.out.println(Data);
    }
}
