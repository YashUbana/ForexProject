package factory;

import com.microsoft.playwright.*;

import java.util.Arrays;
import java.util.Properties;

public class PlaywrightFactory {

    private static final ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<>();
    private static final ThreadLocal<Browser> tlBrowser = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> tlContext = new ThreadLocal<>();
    private static final ThreadLocal<Page> tlPage = new ThreadLocal<>();

    public Page initBrowser(Properties prop) {
        String browserName = prop.getProperty("browser", "chromium").trim().toLowerCase();
        boolean isHeadless = Boolean.parseBoolean(prop.getProperty("headless", "false"));

        tlPlaywright.set(Playwright.create());

        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(isHeadless).setArgs(Arrays.asList("--start-maximized"));

        switch (browserName) {
            case "firefox":
                tlBrowser.set(tlPlaywright.get().firefox().launch(options));
                break;

            case "webkit":
                tlBrowser.set(tlPlaywright.get().webkit().launch(options));
                break;

            default:
                tlBrowser.set(tlPlaywright.get().chromium().launch(options));
        }

        tlContext.set(tlBrowser.get().newContext(
                new Browser.NewContextOptions().setViewportSize(null)
        ));

        tlPage.set(tlContext.get().newPage());
        tlPage.get().navigate(prop.getProperty("url"));

        return getPage();
    }

    public static Page getPage() {
        return tlPage.get();
    }

    public static BrowserContext getContext() {
        return tlContext.get();
    }


    public void closeBrowser() {

        if(tlBrowser.get() != null)
            tlPage.get().close();

        if (tlPlaywright.get() != null)
            tlPlaywright.get().close();

    }
}
