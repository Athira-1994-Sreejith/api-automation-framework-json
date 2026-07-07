package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            // target ഫോൾഡറിനുള്ളിൽ SparkReport.html എന്ന പേരിൽ റിപ്പോർട്ട് ഉണ്ടാക്കുന്നു
            ExtentSparkReporter spark = new ExtentSparkReporter("target/SparkReport.html");
            spark.config().setReportName("API Automation Results");
            spark.config().setDocumentTitle("Test Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Tester", "Athira");
        }
        return extent;
    }
}