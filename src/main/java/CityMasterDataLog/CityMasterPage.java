package CityMasterDataLog;

import BuyModule.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CityMasterPage extends BasePage {

    private Locator countryName;
    private Locator stateOption;
    private Locator cityName;
    private Locator cityCode;
    private Locator latitude;
    private Locator longitude;
    private Locator submitBtn;


    public CityMasterPage(Page page) {
        super(page);
        this.countryName = page.getByPlaceholder("Country Name", new Page.GetByPlaceholderOptions().setExact(true));
        this.stateOption = page.locator("#stateName");
        this.cityName = page.locator("#cityName");
        this.cityCode = page.locator("#cityCodeRef");
        this.latitude = page.locator("#latitude");
        this.longitude = page.locator("#longitude");
        this.submitBtn = page.locator("#saveVendor");
    }


    public void fillData(String... data){
        countryName.fill(data[0]);
        stateOption.click();
        stateOption.selectOption(data[1]);
        cityName.fill(data[2]);
        cityCode.fill(data[3]);
        latitude.fill(data[4]);
        longitude.fill(data[5]);
        page.waitForTimeout(5000);
//        submitBtn.click();
    }


}
