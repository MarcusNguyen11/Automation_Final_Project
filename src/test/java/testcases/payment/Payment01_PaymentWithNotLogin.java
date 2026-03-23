package testcases.payment;

import base.BaseTest;
import drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DetailPage;
import pages.HomePage;
import pages.SearchPage;
import pages.dialog.CommonDialog;
import reports.ExtentReportManager;

import static constants.BaseURL.BASE_URL;

public class Payment01_PaymentWithNotLogin extends BaseTest {


    @Test(description = "Verify that user can't payment with not Login")
    public void Payment01_PaymentWithNotLoginAccount() throws InterruptedException {
        String locationName = "Phan Thiết";
        WebDriver driver = DriverFactory.getDriver();
        HomePage homePage = new HomePage(driver);
        SearchPage searchPage = new SearchPage(driver);
        DetailPage detailPage = new DetailPage(driver);
        //Step 1: Go to https://demo5.cybersoft.edu.vn//
        LOG.info("Step 1: Go to https://demo5.cybersoft.edu.vn/");
        ExtentReportManager.info("Step 1: https://demo5.cybersoft.edu.vn/");
        homePage.navigate(BASE_URL);

        //Step 2: Click Choose Location
        LOG.info("Step 2: Click Choose Location");
        ExtentReportManager.info("Step 2: Click Choose Location");
        homePage.clickLocationOption();

        //Step 3: Choose Location Want To Search
        LOG.info("Step 3: Choose Location Want To Search");
        ExtentReportManager.info("Step 3: Choose Location Want To Search");
        homePage.chooseLocation(locationName);

        //Step 4: Click Button Search
        LOG.info("Step 4: Click Button Search");
        ExtentReportManager.info("Step 4: Click Button Search");
        homePage.clickButtonSearch();

        //Step 5: Choose Room
        LOG.info("Step 5: Choose Room");
        ExtentReportManager.info("Step 5: Choose Room");
        searchPage.clickChooseRoom();

        //Step 6: Payment
        LOG.info("Step 6: Payment");
        ExtentReportManager.info("Step 6: Payment");
        detailPage.clickButtonBooking();

        //VP: Check 'Thông báo chưa đăng nhập' message display
        LOG.info("VP: Check 'Thông báo chưa đăng nhập' message display");
        ExtentReportManager.info("VP: Check 'Thông báo chưa đăng nhập' message display");
        CommonDialog dialog = new CommonDialog(driver);
        String recordedMsg = dialog.getTextMessageNotLogin();
        Assert.assertEquals(recordedMsg, "Vui lòng đăng nhập để tiếp tục đặt phòng.", "Incorrect message!");
        dialog.waitDialogNotLoginDisappear();
    }
}
