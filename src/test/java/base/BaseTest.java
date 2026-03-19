package base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.*;

import utils.ExtentManager;

public class BaseTest {

	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;

	@BeforeMethod
	public void setUp(Method method) {

		extent = ExtentManager.getInstance();
		test = extent.createTest(method.getName());

		playwright = Playwright.create();

		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		BrowserContext context = browser.newContext();

		page = context.newPage();
	}

	@AfterMethod
	public void tearDown(ITestResult result) {

		if (result.getStatus() == ITestResult.FAILURE) {
			test.fail(result.getThrowable());

		} else if (result.getStatus() == ITestResult.SUCCESS) {

			test.pass("Test Passed");
		} else {

			test.skip("Test Skipped");
		}

		extent.flush();
		if (browser != null)
			browser.close();

		if (playwright != null)
			playwright.close();
	}
}