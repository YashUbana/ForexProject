import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitUntilState;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import static  com.microsoft.playwright.assertions.PlaywrightAssertions.*;

class Scratch {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false).setArgs(Collections.singletonList("--start-maximized"))
        );

        Page page = browser.newPage();
        page.navigate("https://sitastra2.thomascook.in/foreign-exchange/buy-forex-online", new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));

        assertThat(page).hasTitle(Pattern.compile("Forex | Buy"));


        page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("Card").setExact(true)).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Select currency & enter amount")).click();
        page.locator("ul.dropdown-menu.show li.dropdown-item:visible").filter(new Locator.FilterOptions().setHasText("USD")).click();




    }
}