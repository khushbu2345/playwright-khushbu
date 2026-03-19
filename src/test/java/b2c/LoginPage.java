package b2c;

import com.microsoft.playwright.Page;

public class LoginPage {
    
    private Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    private String continueWithEmail = "text=Continue with Email";
    private String emailTextbox = "input[type='email']";
    private String sendLinkButton = "text=Send Link";
    private String successMessage = "text=Check your email";

    public void waitForLoginOption() {
        page.waitForSelector(continueWithEmail);
    }

    public void clickContinueWithEmail() {
        page.locator(continueWithEmail).click();
    }

    public void waitForEmailField() {
        page.waitForSelector(emailTextbox);
    }

    public void enterEmail(String email) {
        page.locator(emailTextbox).fill(email);
    }

    public void clickSendLink() {
        page.locator(sendLinkButton).click();
    }

    public boolean isLinkSent() {
        return page.locator(successMessage).isVisible();
    }

    public void loginWithEmail(String email) {
        waitForLoginOption();
        clickContinueWithEmail();
        waitForEmailField();
        enterEmail(email);
        clickSendLink();
    }
}