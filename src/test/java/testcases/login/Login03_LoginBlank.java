package testcases.login;

import base.BaseTest;
import drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.dialog.CommonDialog;
import reports.ExtentReportManager;
import utils.ExcelUtils;

import static constants.BaseURL.BASE_URL;

public class Login03_LoginBlank extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return ExcelUtils.getData("src/test/resources/DataTest/login.xlsx", "Sheet2");
    }

    @Test(dataProvider = "loginData",description = "Verify that user can not login with wrong information")
    public void Login03_LoginBlankInformation (String email, String password, String description) {
            System.out.println("Running with: " + description);

            WebDriver driver = DriverFactory.getDriver();
            HomePage homePage = new HomePage(driver);

            //Step 1: Go to https://demo5.cybersoft.edu.vn//
            LOG.info("Step 1: Go to https://demo5.cybersoft.edu.vn/");
            ExtentReportManager.info("Step 1: https://demo5.cybersoft.edu.vn/");
            homePage.navigate(BASE_URL);

            //Step 2: Click 'Đăng Nhập' link on the top right
            LOG.info("Step 2: Click 'Đăng nhập' link on the top right");
            ExtentReportManager.info("Step 2: Click 'Đăng Nhập' link on the top right");
            homePage.getTopBarNavigation().navigateLoginPage();


            LOG.info("Step 3: Enter email");
            ExtentReportManager.info("Step 3: Enter email");
            LOG.info("Step 4: Enter password");
            ExtentReportManager.info("Step 4: Enter password");
            LOG.info("Step 5: Enter Click 'Đăng Nhâp'");
            ExtentReportManager.info("Step 5: Enter Click 'Đăng Nhâp'");
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login(email, password);

            //VP: Check 'Vui lòng không bỏ trống' message display
            LOG.info("VP: Check 'Vui lòng không bỏ trống' message display");
            ExtentReportManager.info("VP: Check 'Vui lòng không bỏ trống' message display");
            CommonDialog dialog = new CommonDialog(driver);
            String recordedMsg = dialog.getTextMessageLoginError();
            Assert.assertEquals(recordedMsg, "Vui lòng không bỏ trống", "Incorrect message!");
    }
}
