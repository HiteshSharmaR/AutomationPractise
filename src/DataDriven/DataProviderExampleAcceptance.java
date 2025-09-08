package DataDriven;

import org.testng.annotations.Test;

public class DataProviderExampleAcceptance {

    @Test(dataProvider = "Context", dataProviderClass = DataProviderExample.class )
    public void Acceptance1(String Data){
        System.out.println(Data);
    }

    @Test(dataProvider = "Context", dataProviderClass = DataProviderExample.class )
    public void Acceptance2(String Data){
        System.out.println(Data);
    }

    @Test(dataProvider = "Context", dataProviderClass = DataProviderExample.class )
    public void Acceptance3(String Data){
        System.out.println(Data);
    }
}
