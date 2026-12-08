package base;

import BuyModule.OrderDetailPage;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Tracing;
import factory.PlaywrightFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

import java.nio.file.Paths;
import java.util.Properties;

public class BaseTest {

    protected PlaywrightFactory pf;
    protected Page page;
    protected Properties prop;
    protected OrderDetailPage odp;

    @BeforeMethod
    public void setUp() {
        prop = ConfigReader.initProperties();

        pf = new PlaywrightFactory();
        page = pf.initBrowser(prop);

        PlaywrightFactory.getContext().tracing().start(
                new Tracing.StartOptions()
                        .setScreenshots(true)
                        .setSnapshots(true)
                        .setSources(true)
        );

        odp = new OrderDetailPage(page);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        if(result.getStatus() == ITestResult.FAILURE) {
            page.screenshot(
                    new Page.ScreenshotOptions()
                            .setPath(Paths.get("target/screenshot"+testName+".png"))
                            .setFullPage(true)
            );

            PlaywrightFactory.getContext().tracing().stop(
                    new Tracing.StopOptions()
                            .setPath(Paths.get("target/traces"+testName+"-trace.zip"))
            );

        }else {
            PlaywrightFactory.getContext().tracing().stop();
        }

//        pf.closeBrowser();

    }
}
