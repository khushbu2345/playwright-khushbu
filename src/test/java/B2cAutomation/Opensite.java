package B2cAutomation;

import org.testng.annotations.Test;
import base.BaseTest;

public class Opensite extends BaseTest {

    @Test
    public void verifyTitle() {

        page.navigate("https://www.raynatours.com/");

        page.waitForLoadState();

        System.out.println("The page title is : " + page.title());
		

	}

////////////	  public static void main(String[] args) {
//////////
//////////		try (Playwright playwright = Playwright.create()) {
//////////			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
//////////			Page page = browser.newPage();
//////////			page.navigate("https://www.raynatours.com/");
////////
////////			System.out.println("the page title is : " + page.title());
//////			browser.close(); */
////		}  
//
//	} 
}