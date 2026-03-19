package b2c;

import com.microsoft.playwright.Page;

public class EmailPage {

    private Page page;

    public EmailPage(Page page) {
        this.page = page;
    }

    private String emailInput = "#useremail";
    private String passwordInput = "input[name='passwd']";
    private String loginButton = "input[type='submit']";
    private String goToInbox = "text=Go to Inbox";

    public void openEmailInbox(String url) {
        page.navigate(url);
        page.waitForLoadState();
    }

    public void login(String email, String password) {
        page.locator(emailInput).fill(email);
        page.locator(passwordInput).fill(password);
        page.locator(loginButton).click();
        page.waitForLoadState();
    }

    public void goToInbox() {
        page.locator(goToInbox).click();
    }
	
	

}
