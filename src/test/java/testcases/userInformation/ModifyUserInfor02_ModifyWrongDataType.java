package testcases.userInformation;

import base.BaseTest;
import drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashBoardPage;
import pages.HomePage;
import pages.LoginPage;
import pages.dialog.CommonDialog;
import reports.ExtentReportManager;
import utils.ExcelUtils;

import static constants.BaseURL.BASE_URL;

public class ModifyUserInfor02_ModifyWrongDataType extends BaseTest {

    @DataProvider(name = "modifyData")
    public Object[][] getModifyData() {
        return ExcelUtils.getData("src/test/resources/DataTest/modify.xlsx", "Sheet1");
    }

    @Test(dataProvider = "modifyData", description = "Modify User Information Wrong Data Type")
    public void ModifyUserInfor02_ModifyUserInformationWrongDataType(String phoneNumber, String fullName, String birthday, String description) throws InterruptedException {
        String email = "test02@example.com";
        String password = "123456cba";
        System.out.println("Run with: " + description);
        WebDriver driver = DriverFactory.getDriver();
        HomePage homePage = new HomePage(driver);
        DashBoardPage dashBoardPage = new DashBoardPage(driver);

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

        //Step 6: Click 'DashBoard' navigate to DashBoard Page
        LOG.info("Step 6: Click 'DashBoard' navigate to DashBoard Page");
        ExtentReportManager.info("Step 6: Click 'DashBoard' navigate to DashBoard Page");
        homePage.getTopBarNavigation().waitUserInformationAppear();
        homePage.getTopBarNavigation().navigateDashBoard();
        dashBoardPage.waitForDashBoard();

        //Step 7: Click 'Chinh sua ho so' to modify user information
        LOG.info("Step 7: Click 'Chinh sua ho so' to modify user information");
        ExtentReportManager.info("Step 7: Click 'Chinh sua ho so' to modify user information");
        Thread.sleep(1000);
        dashBoardPage.clickEditInforUser();

        //Step 8: Enter phone number
        LOG.info("Step 8: Enter phone number");
        ExtentReportManager.info("Step 8: Enter phone number");
        dashBoardPage.enterPhoneNumber(phoneNumber);

        //Step 9: Enter gender
//        System.out.println("Step 9: Enter gender");
//        registerPage.enterGender("Nam");


        //Step 10: Enter full name
        LOG.info("Step 10: Enter full name");
        ExtentReportManager.info("Step 10: Enter full name");
        dashBoardPage.enterFullName(fullName);

        //Step 11: Enter birthday
        LOG.info("Step 11: Enter birthday");
        ExtentReportManager.info("Step 11: Enter birthday");
        dashBoardPage.enterBirthday(birthday);

        //VP: Check 'Lỗi input data sai format' message display
        LOG.info("VP: Check 'Lỗi input data sai format' message display");
        ExtentReportManager.info("VP: Check 'Lỗi input data sai format' message display");
        CommonDialog dialog = new CommonDialog(driver);
        String recordedMsg = dialog.getTextMessageErrorField();
        Assert.assertTrue( recordedMsg.equals("Họ tên không hợp lệ!") || recordedMsg.equals("Sai định dạng số điện thoại!") || recordedMsg.equals("Vui lòng nhập số điện thoại!")
                         || recordedMsg.equals("Vui lòng chọn ngày sinh!") || recordedMsg.equals("Vui lòng nhập họ tên!")
                , "Incorrect message!");
        Thread.sleep(1000);
    }
}
