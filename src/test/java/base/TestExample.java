package base;

import org.testng.annotations.Test;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class TestExample extends BaseTest {

    @Test
    public void test() {

    	 page.navigate("https://www.raynatours.com/",
                 new Page.NavigateOptions().setTimeout(60000));

         page.getByRole(AriaRole.LINK, 
             new Page.GetByRoleOptions().setName("Holidays Holidays")).click();

        page.navigate("https://www.raynatours.com/holidays");

        page.getByRole(AriaRole.LINK, 
            new Page.GetByRoleOptions().setName("Holidays Packages in Dubai")).click();

        page.navigate("https://www.raynatours.com/dubai-packages");

        page.getByRole(AriaRole.LINK, 
            new Page.GetByRoleOptions().setName("Dubai Stopover Express New")).click();

        page.getByRole(AriaRole.LINK, 
            new Page.GetByRoleOptions().setName("Email")).click();

        page.getByRole(AriaRole.BUTTON, 
            new Page.GetByRoleOptions().setName("Thu Mar 19")).click();

        page.getByRole(AriaRole.BUTTON, 
            new Page.GetByRoleOptions().setName("More dates")).click();

        page.getByTestId("DateInputHoliday.button[1]").click();

        page.getByRole(AriaRole.BUTTON, 
            new Page.GetByRoleOptions().setName("27")).nth(1).click();

        page.getByRole(AriaRole.BUTTON, 
            new Page.GetByRoleOptions().setName("No, I haven’t Need also a")).click();

        page.getByRole(AriaRole.BUTTON, 
            new Page.GetByRoleOptions().setName("Send Request")).click();

        page.getByRole(AriaRole.TEXTBOX, 
            new Page.GetByRoleOptions().setName("Enter your full name"))
            .fill("khushbu");

        page.getByTestId("PhoneNumberInput.div[2]")
            .getByTestId("BaseTextInput.input")
            .fill("7485415263");

        page.getByRole(AriaRole.TEXTBOX, 
            new Page.GetByRoleOptions().setName("Enter your email"))
            .fill("khushbu.b@technoheaven.net");

        page.getByTestId("PromotionMailConfirmationInput.div")
            .getByRole(AriaRole.BUTTON).click();

        page.getByRole(AriaRole.BUTTON, 
            new Page.GetByRoleOptions().setName("Submit Request")).click();

        page.navigate("https://www.raynatours.com/");
    }
}