package utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ExtentListener implements ITestListener {
    private static ExtentReports extent = ExtentManager.getInstance();
    // 🎯 നമ്മൾ നേരത്തെ തിരഞ്ഞ അതേ 'test' ഒബ്‌ജക്റ്റ് ഇവിടെ public static ആയി ഡിക്ലയർ ചെയ്യുന്നു
    public static ExtentTest test; 

    @Override
    public void onTestStart(ITestResult result) {
        // ഓരോ ടെസ്റ്റ് മെത്തേഡ് തുടങ്ങുമ്പോഴും റിപ്പോർട്ടിൽ ഒരു എൻട്രി ഉണ്ടാക്കുന്നു
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test passed successfully!");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail("Test Failed: " + result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        // ടെസ്റ്റ് എല്ലാം കഴിഞ്ഞ് റിപ്പോർട്ട് ഫൈനലായി സേവ് ചെയ്യുന്നു
        extent.flush();
    }
}