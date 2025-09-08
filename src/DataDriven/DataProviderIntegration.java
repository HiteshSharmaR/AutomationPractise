package DataDriven;

import org.testng.annotations.Test;

public class DataProviderIntegration {

    @Test(dataProvider = "Context", dataProviderClass = DataProviderExample.class )
    public void integration1(String Data){
        System.out.println(Data);
    }


    @Test(dataProvider = "Context", dataProviderClass = DataProviderExample.class )
    public void integration2(String Data){
        System.out.println(Data);
    }
}
