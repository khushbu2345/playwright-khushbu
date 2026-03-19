package b2c;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.ScreenshortsUtil;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Paths;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class BaseB2c {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;
    protected BrowserContext context;

    // 🔥 Extent Report
    protected static ExtentReports extent;
    protected static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @BeforeSuite
    public void setupReport() {
        ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/ExtentReport.html");

        reporter.config().setReportName("B2C Automation Report");
        reporter.config().setDocumentTitle("Execution Report");
        reporter.config().setTheme(com.aventstack.extentreports.reporter.configuration.Theme.STANDARD);

        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Tester", "Khushbu");
        extent.setSystemInfo("Project", "B2C");
        extent.setSystemInfo("Env", "QA");
    }

    @BeforeMethod
    public void setup() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(500)
        );

        context = browser.newContext();
        page = context.newPage();
    }

    // 🔥 AFTER METHOD WITH SCREENSHOT & REPORTING
    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {

            test.get().fail(result.getThrowable());

            // ✅ Screenshot
            String screenshotPath = ScreenshortsUtil.takeScreenshot(page, result.getName());
            
            System.out.println("***screenshotPath: "+screenshotPath);
            String projectPath = System.getProperty("user.dir");
            String absoluteScreenshotPath = projectPath + "/" + screenshotPath;
            System.out.println(" *** absoluteScreenshotPath : "+absoluteScreenshotPath);
            test.get().addScreenCaptureFromPath(absoluteScreenshotPath);

        } else if (result.getStatus() == ITestResult.SUCCESS) {

            test.get().pass("Test Passed ✅");

        } else {

            test.get().skip("Test Skipped");
        }

        // Close Playwright resources
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    @AfterSuite
    public void tearDownReport() {
        if (extent != null) extent.flush(); // 🔥 MUST
    }

    // 🔥 Screenshot Utility (optional if ScreenshortsUtil exists)
    public String captureScreenshot(String name) {

        String path = "test-output/" + name + ".jpg";

        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get(path)));

        return path;
    }
}