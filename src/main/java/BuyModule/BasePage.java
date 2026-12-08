package BuyModule;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;

public class BasePage {

    protected final Page page;

    public BasePage(Page page) {
        this.page = page;
    }
    //click
    protected void click(Locator locator){
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        locator.click();
    }

    //text fill
    protected void fill(Locator locator, String text) {
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        locator.fill(text);
    }

    //Select dropdown
    protected void selectByLabel (Locator dropdownLocator, String visibleText){
        dropdownLocator.selectOption(new SelectOption().setLabel(visibleText));
    }

    //Read visible text
    protected String getText(Locator locator) {
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return locator.textContent().trim();
    }

    //isVisible
    protected boolean isVisible(Locator locator) {
        return locator.isVisible();
    }


    protected void fillAndTab (Locator locator, String text) {
        locator.fill(text);
        locator.press("Tab");
    }
}
