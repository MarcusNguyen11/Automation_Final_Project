package testcases.userInformation;

import base.BaseTest;
import drivers.DriverFactory;
import org.openqa.selenium.NotFoundException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashBoardPage;
import pages.HomePage;
import pages.LoginPage;
import pages.dialog.CommonDialog;
import reports.ExtentReportManager;

import static constants.BaseURL.BASE_URL;

public class ModifyUserInfor01_VerifyModifyUserInforSuccess extends BaseTest {

    @Test(description = "Modify User Information and Veriry Modify Success")
    public void ModifyUserInformation01_ModifyUserInformationSuccessFully() throws InterruptedException {
        String email = "test02@example.com";
        String password = "123456cba";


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
        dashBoardPage.clickEditInforUser();

        String phoneNumber = "0921554321";
        String fullName = "Tom";
        String birthday = "25/08/1970";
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

        //Step 12: Click Button 'Cập nhật'
        LOG.info("Click Button 'Cập nhật'");
        ExtentReportManager.info("Click Button 'Cập nhật'");
        dashBoardPage.clickUpdate();

        //VP: Check 'Cập nhật thành công thành công' message display
        LOG.info("Check 'Cập nhật thành công thành công' message display");
        ExtentReportManager.info("Check 'Cập nhật thành công thành công' message display");
        CommonDialog dialog = new CommonDialog(driver);
        dialog.waitDialogAppear();
        String recordedMsg = dialog.getTextLatest();
        Assert.assertEquals(recordedMsg, "Cập nhật thông tin thành công", "Update User Information Fail!");
        dialog.waitDialogDisappear();
    }
}
