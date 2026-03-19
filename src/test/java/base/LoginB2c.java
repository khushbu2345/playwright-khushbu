package base;

import org.testng.annotations.Test;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
public class LoginB2c extends BaseTest {

    @Test
    public void test() throws InterruptedException {
    	
    	test.info("Nvaigating to login page");

    	// Open website
        page.navigate("https://www.raynatours.com/");
 
        // Wait for page load
        page.waitForTimeout(3000);
 
        // Click user icon (top right)
        page.locator("button:has(use[href*='user'])").click();
 
        // Wait for My Account popup
        page.waitForSelector("text=Login Now");
 
        // Click Login Now
        page.locator("text=Login Now").click();
        
     // Wait for second popup (Login popup)
        page.waitForSelector("text=Continue with Email");
 
        // Click Continue with Email
        page.locator("text=Continue with Email").click();
        
        // Email input wait
        test.info("Adding email");
        page.waitForSelector("input[type='email']");
 
        // Email fill
        page.locator("input[type='email']")
            .fill("khushbu.b@technoheaven.net");
 
        // Send Link click
        test.info("Click Send Link");
        page.locator("text=Send Link").click();
        
        
        // 🔴 NEW TAB OPEN
        Page page2 = page.context().newPage();

     // Open RediffmailPro inbox
        page2.navigate("https://www.rediffmailpro.com/cgi-bin/login.cgi");

        // wait for inbox load
        page2.waitForLoadState();

        page2.waitForLoadState();

        // email
        page2.locator("#useremail").fill("khushbu.b@technoheaven.net");

        // password
        page2.locator("input[name='passwd']").fill("'~Q{y_&2\\.k!");

        // login
        page2.locator("input[type='submit']").click();

     // wait page load
        page2.waitForLoadState();

        // click Go to Inbox
        page2.locator("text=Go to Inbox").click();
        
        Thread.sleep(60000);
        
        test.info("checking homepage");
        
        test.info("All Step Completed");

        
    }
}