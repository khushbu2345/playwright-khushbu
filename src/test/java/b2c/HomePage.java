package b2c;

import com.microsoft.playwright.Page;

public class HomePage {
    
    private Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    // ✅ URL add here
    private String url = "https://www.raynatours.com/";

    private String userIcon = "button:has(use[href*='user'])";
    private String loginNow = "text=Login Now";

    public void openWebsite(String url) {
        page.navigate(url);
    }

    public void clickUserIcon() {
        page.locator(userIcon).click();
    }
    
    public void clickLoginNow() {
        page.locator(loginNow).click();
    }
}