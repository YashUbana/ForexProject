package CityMasterDataLog;

import BuyModule.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AdminLogin extends BasePage {

    private final Locator email;
    private final Locator password;
    private final Locator pin;
    private final Locator loginBtn;
    private final Locator productMaster;
    private final Locator pmForexTab;
    private final Locator forexTabAddBtn;


    public AdminLogin(Page page) {
        super(page);
        this.email = page.getByPlaceholder("Username");
        this.password = page.getByPlaceholder("Password", new Page.GetByPlaceholderOptions().setExact(true));
//        page.waitForTimeout(5000);
        this.pin = page.getByPlaceholder("Pin", new Page.GetByPlaceholderOptions().setExact(true));
        this.loginBtn = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login").setExact(true));
        this.productMaster = page.locator("xpath = //h6[@id='ui-id-1']");
        this.pmForexTab = page.locator("xpath = //a[@id='3']");
        this.forexTabAddBtn = page.locator("xpath = //a[@href='createForexCity.jsp?type=Add']");
    }

    public void doLogin(String username, String pass, String code){
        email.fill(username);
        password.fill(pass);
        pin.fill(code);
        loginBtn.click();
    }

    public void dashBoard(){
        productMaster.click();
        pmForexTab.click();
        forexTabAddBtn.click();
    }



}
