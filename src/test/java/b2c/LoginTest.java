package b2c;

import org.testng.SkipException;
import org.testng.annotations.Test;
import org.testng.Assert;
import com.microsoft.playwright.Page;

public class LoginTest extends BaseB2c {

    @Test
    public void loginB2CTest1() throws InterruptedException {

        test.set(extent.createTest("B2C Login Test - Pass"));
        test.get().assignAuthor("Khushbu");
        test.get().assignCategory("Login Flow");

        page.navigate("https://www.raynatours.com/");
        page.waitForTimeout(3000);

        test.get().info("Clicking user icon");
        page.locator("button:has(use[href*='user'])").click();

        test.get().info("Waiting for Login popup");
        page.waitForSelector("text=Login Now");

        test.get().info("Clicking Login Now");
        page.locator("text=Login Now").click();

        test.get().info("Waiting for Continue with Email");
        page.waitForSelector("text=Continue with Email");

        test.get().info("Click Continue with Email");
        page.locator("text=Continue with Email").click();

        page.waitForSelector("input[type='email']");
        page.locator("input[type='email']").fill("khushbu.b@technoheaven.net");

        test.get().info("Click Send Link");
        page.locator("text=Send Link").click();

        // 🔴 NEW TAB
        Page page2 = page.context().newPage();
        page2.navigate("https://www.rediffmailpro.com/cgi-bin/login.cgi");
        page2.waitForLoadState();

        page2.locator("#useremail").fill("khushbu.b@technoheaven.net");
        page2.locator("input[name='passwd']").fill("'~Q{y_&2\\.k!");
        page2.locator("input[type='submit']").click();

        page2.waitForLoadState();

        // click inbox
        page2.locator("text=Go to Inbox").click();
        page2.waitForLoadState();

        page2.waitForSelector("text=Inbox", new Page.WaitForSelectorOptions().setTimeout(60000));

        boolean isInboxVisible = page2.locator("text=Inbox").count() > 0;

        System.out.println("Inbox found elements: " + page2.locator("text=Inbox").count());

        Assert.assertTrue(isInboxVisible, "Inbox not visible");
        test.get().pass("Inbox opened successfully ✅");
    }

    @Test
    public void loginB2CTest2() {
        test.set(extent.createTest("B2C Login Test - Skipped"));
        throw new SkipException("Skipping this Test");
    }

    @Test
    public void loginB2CTest13() throws InterruptedException {

        test.set(extent.createTest("B2C Login Test - Pass"));
        test.get().assignAuthor("Khushbu");
        test.get().assignCategory("Login Flow");

        try {

            page.navigate("https://www.raynatours.com/");
            page.waitForTimeout(3000);

            test.get().info("Clicking user icon");
            page.locator("button:has(use[href*='user'])").click();

            test.get().info("Waiting for Login popup");
            page.waitForSelector("text=Login Now");

            test.get().info("Clicking Login Now");
            page.locator("text=Login Now").click();

            test.get().info("Waiting for Continue with Email");
            page.waitForSelector("text=Continue with Email");

            test.get().info("Click Continue with Email");
            page.locator("text=Continue with Email").click();

            page.waitForSelector("input[type='email']");
            page.locator("input[type='email']").fill("khushbu.b@technoheaven.net");

            test.get().info("Click Send Link");
            page.locator("text=Send Link").click();

            // 🔴 NEW TAB
            Page page2 = page.context().newPage();
            page2.navigate("https://www.rediffmailpro.com/cgi-bin/login.cgi");
            page2.waitForLoadState();

            page2.locator("#useremail").fill("khushbu.b@technoheaven.net");
            page2.locator("input[name='passwd']").fill("'~Q{y_&2\\.k!");
            page2.locator("input[type='submit']").click();

            page2.waitForLoadState();

            // Inbox open
            page2.locator("text=Go to Inbox").click();
            page2.waitForLoadState();

            // ✅ VALIDATION
            page2.waitForSelector("text=Inbox", new Page.WaitForSelectorOptions().setTimeout(60000));

            boolean isInboxVisible = page2.locator("text=Inbox").count() > 0;

            // ❌ fail automatically if false
            Assert.assertTrue(isInboxVisible, "Inbox not visible ❌");

            // ✅ pass
            test.get().pass("Inbox opened successfully ✅");

        } catch (Exception e) {

            // ❌ fail in extent report
            test.get().fail("Test Failed ❌: " + e.getMessage());

            throw e; // IMPORTANT
        }
    
    }
}