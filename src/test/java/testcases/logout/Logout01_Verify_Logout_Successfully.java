package testcases.logout;

import base.BaseTest;
import drivers.DriverFactory;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

import pages.dialog.CommonDialog;
import reports.ExtentReportManager;


import static constants.BaseURL.BASE_URL;

public class Logout01_Verify_Logout_Successfully extends BaseTest {

    @Test(description = "Verify that user can logout successfully after login")
    public void Logout01_Logout_Successfully() throws InterruptedException {
    String email = "test02@example.com";
    String password = "123456cba";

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
        Thread.sleep(5000);

        LOG.info("Step 6: Enter Click 'Đăng Xuất'");
        ExtentReportManager.info("Step 5: Enter Click 'Đăng Xuất'");
        homePage.getTopBarNavigation().navigateLogout();

        LOG.info("VP: Check 'Đăng Xuất Thành Công' message display");
        ExtentReportManager.info("VP: Check 'Đăng Xuất Thành Công' message display");
        CommonDialog dialog = new CommonDialog(driver);
        String recordedMsg = dialog.getTextLatest();
        Assert.assertEquals(recordedMsg, "Đăng xuất thành công!", "Incorrect logout message !");
        dialog.waitDialogDisappear();
    }
}
