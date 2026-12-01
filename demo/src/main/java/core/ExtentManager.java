package core;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    private static ExtentReports extent=null;

    public static ExtentReports getInstance(){

        if(extent == null){

            String timestamp = new SimpleDateFormat("MM_dd_HH_ss").format(new Date());
            String reportPath = "Extent_Test/Report_" + timestamp + ".html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setReportName("Automation Report");
            spark.config().setDocumentTitle("Test Result");
            
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("java", System.getProperty("java.version"));
        }
        return extent;
    }
}
