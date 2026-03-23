package testcases.login;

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

public class Login01_Verify_Login_Successfully extends BaseTest {

    @Test(description = "Verify that user can login successfully with valid information")
    public void Login01_Login_Successfully(){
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

//        Step 6: Verify user login successfully
        //VP: VP: Check 'Dang Nhap Thanh Cong' message display"
        LOG.info("VP: Check 'Dang Nhap Thanh Cong' message display");
        ExtentReportManager.info("VP: Check 'Dang Nhap Thanh Cong' message display");
        CommonDialog dialog = new CommonDialog(driver);
        String recordedMsg = dialog.getTextMessage();
        Assert.assertEquals(recordedMsg, "Đăng nhập thành công", "Incorrect register message !");
        dialog.waitDialogDisappear();
    }
}

