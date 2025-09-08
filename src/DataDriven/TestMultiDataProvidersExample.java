package DataDriven;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestMultiDataProvidersExample {

    @Test(dataProvider = "testGroup")
    public void test1(int testData1, int testData2){
        int testData3= testData1 +20;
        Assert.assertEquals(testData3,testData2);
    }

    @DataProvider
    public Object[][] testGroup(){
        return new Object[][]{
            {100,120},
            {200,220},
            {300,320},
            {400,450}
        };
    }
}
