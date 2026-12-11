package GenericUtilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenerImplementation implements ITestListener, ISuiteListener {

    ExtentReports report;
    ExtentTest test;
    UtilityClassObject uobj = new UtilityClassObject();

    @Override
    public void onStart(ISuite suite) {
        String date = new Date().toString().replaceAll(" ", "_").replaceAll(":", "-");
        ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report" + date + ".html");
        spark.config().setDocumentTitle("crm vtiger Extent Report");
        spark.config().setReportName("Report");
        spark.config().setTheme(Theme.DARK);

        report = new ExtentReports();
        report.attachReporter(spark);
        report.setSystemInfo("OS", "Windows11");
    }

    @Override
    public void onFinish(ISuite suite) {
        System.out.println("====Suite Excecution Finished====");
        if (report != null) {
            report.flush();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        System.out.println(methodName + "====Excecution Started====");
        test = report.createTest(methodName);
        UtilityClassObject utilityClassObject = new UtilityClassObject();
        utilityClassObject.setTest(test);
        if (UtilityClassObject.getTest() != null) {
            UtilityClassObject.getTest().log(Status.INFO, "===Excecution Started===");
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        System.out.println(methodName + "====Execution Successful====");
        if (UtilityClassObject.getTest() != null) {
            UtilityClassObject.getTest().log(Status.PASS, "===Execution Successful===");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        System.out.println(methodName + "====Execution Failed====");

        if (result.getThrowable() != null) {
            result.getThrowable().printStackTrace();
        }

        if (UtilityClassObject.getTest() != null) {
            UtilityClassObject.getTest().log(Status.FAIL, result.getThrowable());
        }

        if (UtilityClassObject.getDriver() != null) {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            TakesScreenshot ts = (TakesScreenshot) UtilityClassObject.getDriver();
            File src = ts.getScreenshotAs(OutputType.FILE);
            String screenshotPath = "./Screenshots/" + methodName + "_" + timestamp + ".png";
            File dst = new File(screenshotPath);
            try {
                FileUtils.copyFile(src, dst);
                if (UtilityClassObject.getTest() != null) {
                    String base64 = ts.getScreenshotAs(OutputType.BASE64);
                    UtilityClassObject.getTest().addScreenCaptureFromBase64String(base64, methodName);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Driver is null; skipping screenshot for " + methodName);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        System.out.println(methodName + "====Execution Skipped====");
        if (UtilityClassObject.getTest() != null) {
            UtilityClassObject.getTest().log(Status.SKIP, "====Execution Skipped====");
        }
    }
}