package tests;

import CityMasterDataLog.AdminLogin;
import CityMasterDataLog.CityMasterPage;
import base.BaseTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ExcelUtil;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class AdminLoginTest extends BaseTest {

    @DataProvider(name = "cityExcelData")
    public Object[][] getCityData() {

        try {
            String path = "src/main/resources/DemoCityMasterData.xlsx";
            Object[][] data = ExcelUtil.getTestData(path, "Sheet1");
            System.out.println("Loaded rows from Excel: " + data.length);
            return data;
        } catch (Throwable t) {
            t.printStackTrace(); // Forces the exact error to appear in IntelliJ's console
            throw new RuntimeException(t);
        }
    }

    @Test(dataProvider = "cityExcelData")
    public void verfiyLogin(String... data) {
        AdminLogin adminLogin = new AdminLogin(page);
        CityMasterPage cityMasterPage = new CityMasterPage(page);

        adminLogin.doLogin("ubanay", "Travel@2026@","544209");
        adminLogin.dashBoard();


        cityMasterPage.fillData(data);

        page.waitForTimeout(3000);
        assertThat(page).hasURL("https://sitastra2.thomascook.in/tcadmin/Login");
    }

}
