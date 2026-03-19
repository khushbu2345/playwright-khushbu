package utils;

import com.microsoft.playwright.Page;

import freemarker.template.SimpleDate;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshortsUtil {

    // 🔹 Single screenshot method
    public static String takeScreenshot(Page page, String name) {
    	
    	String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        // Folder where screenshots will be saved
    	 String path = "test-output/screenshots/" + name + "_" + timestamp + ".jpg";
   
        // Take full-page screenshot
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get(path))
                .setFullPage(false));
        return path; // returns relative path for Extent Reports
    }
}