package Utils;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

    private static ExtentReports extent;

    public static ExtentReports getReportObject() {

        if (extent == null) {

            
            String reportFolder = System.getProperty("user.dir") + "\\reports";
            new File(reportFolder).mkdirs();

            String path = reportFolder + "\\index.html";

            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
            reporter.config().setReportName("Web Automation Report Results");
            reporter.config().setDocumentTitle("TEST RESULTS");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Tester", "Akki");
        }

        return extent;
    }
}
