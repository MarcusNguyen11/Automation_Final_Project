package testcases.register;

import base.BaseTest;
import drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;
import pages.dialog.CommonDialog;
import reports.ExtentReportManager;
import utils.ExcelUtils;

import static constants.BaseURL.BASE_URL;

public class Register03_UserInputWrongFormatData extends BaseTest {
    @DataProvider(name = "registerData")
    public Object[][] getRegisterData() {
        return ExcelUtils.getData("src/test/resources/DataTest/register.xlsx", "Sheet2");
    }

    @Test(dataProvider = "registerData", description = "Verify that user can not register with blank information")
    public void Register03_UserInputWrongFormatDataType(String name, String email, String password, String phoneNumber, String birthday, String description) {
            System.out.println("Run with: " + description);

            WebDriver driver = DriverFactory.getDriver();

            HomePage homePage = new HomePage(driver);
            RegisterPage registerPage = new RegisterPage(driver);

            //Step 1: Go to https://demo1.cybersoft.edu.vn/
            LOG.info("Step 1: Go to https://demo5.cybersoft.edu.vn/");
            ExtentReportManager.info("Step 1: https://demo5.cybersoft.edu.vn/");
            homePage.navigate(BASE_URL);

            //Step 2: Click 'Đăng Ký' link on the top right
            LOG.info("Step 2: Click 'Đăng ký' link on the top right");
            ExtentReportManager.info("Step 2: Click 'Đăng Ký' link on the top right");
            homePage.getTopBarNavigation().navigateResgisterPage();

            //Step 3: Enter full name
            LOG.info("Step 3: Enter full name");
            ExtentReportManager.info("Step 3: Enter full name");
            registerPage.enterFullName(name);

            //Step 4: Enter email
            LOG.info("Step 4: Enter email");
            ExtentReportManager.info("Step 4: Enter email");
            registerPage.enterEmail(email);

            //Step 5: Enter password
            LOG.info("Step 5: Enter password");
            ExtentReportManager.info("Step 5: Enter password");
            registerPage.enterPassword(password);

            //Step 6: Enter phone number
            LOG.info("Step 6: Enter phone number");
            ExtentReportManager.info("Step 6: Enter phone number");
            registerPage.enterPhoneNumber(phoneNumber);

            //Step 7: Enter birthday
            LOG.info("Step 7: Enter birthday");
            ExtentReportManager.info("Step 7: Enter birthday");
            registerPage.enterBirthday(birthday);

            //Step 8: Click 'Đăng Ky' button
            LOG.info("Step 8: Click 'Đăng Ky' button");
            ExtentReportManager.info("Step 8: Click 'Đăng Ky' button");
            registerPage.clickRegister();

            //VP: Check 'Lỗi input data sai format' message display
            LOG.info("VP: Check 'Lỗi input data sai format' message display");
            ExtentReportManager.info("VP: Check 'Lỗi input data sai format' message display");
            CommonDialog dialog = new CommonDialog(driver);
            String recordedMsg = dialog.getTextMessageErrorField();
            Assert.assertTrue(recordedMsg.equals("Vui lòng nhập đúng định dạng email") || recordedMsg.equals("Số điện thoại không hợp lệ")
                            || recordedMsg.equals("Vui lòng nhập đúng định dạng tên") || recordedMsg.equals("Vui lòng nhập đúng định dạng password")
                    , "Incorrect message!");
    }
}
