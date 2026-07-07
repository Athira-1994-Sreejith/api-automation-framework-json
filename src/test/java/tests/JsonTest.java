package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import endpoints.JsonEndPoint;
import models.UserResponse;
import utils.ExcelReader;
import utils.ExtentListener;

public class JsonTest extends BaseTest {
	
	

    // 🎯 1. Supplying the data from Excel
    @DataProvider(name = "ExcelData")
    public Object[][] getExcelData() {
        // Sheet1 ലുള്ള ഡാറ്റ എടുക്കുന്നു
        return ExcelReader.getTestData("Sheet1");
    }

    // 🎯 2. Linking dataprovider
    @Test(dataProvider = "ExcelData")
    public void testCreatePostWithExcel(String title, String body, String userId) {
    	ExtentListener.test.info("Test Starting");
       // System.out.println("=== EXECUTING DATA DRIVEN TEST FOR: " + title + " ===");
        ExtentListener.test.info("EXECUTING DATA DRIVEN TEST FOR: "+ title);
        
        // From excel userid is taken as String, convert it to String
        int uId = Integer.parseInt(userId);
        
        
        // calling the api
        UserResponse response = JsonEndPoint.endtoendexecution(title, body, uId);
        ;
        
        // അസെർഷനുകൾ
        Assert.assertNotNull(response.getId(), "Failed to generate ID!");
        Assert.assertEquals(response.getTitle(), title, "Title mismatch!");
        ExtentListener.test.info("Test passed for :"+title);
        ExtentListener.test.info("Id :"+response.getId());
        
      //  System.out.println("=== TEST PASSED FOR ID: " + response.getId() + " ===\n");
    }
}