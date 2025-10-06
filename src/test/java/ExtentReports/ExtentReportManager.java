package ExtentReports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentReportManager {
    public static ExtentReports extentReportSetup() {
        return null;
    }

    public static class extentreportmanager {

        private static final String reportDir = System.getProperty("user.dir") + "/Reports/inventory.html";

        public static ExtentReports extentReportSetup(){

            ExtentReports extentReports = new ExtentReports();
            ExtentSparkReporter extentSparkReporter = new ExtentSparkReporter(new File(reportDir));
            extentReports.attachReporter(extentSparkReporter);

            extentSparkReporter.config().setDocumentTitle("Extent Report");
            extentSparkReporter.config().setReportName("Inventory");

            extentReports.setSystemInfo("OS",System.getProperty("os.name"));
            extentReports.setSystemInfo("Execution Machine",System.getProperty("user.name"));



            return extentReports;
        }


    }
}
