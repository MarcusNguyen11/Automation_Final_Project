package testcases.register;

import base.BaseTest;
import drivers.DriverFactory;

import org.openqa.selenium.WebDriver;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

import pages.RegisterPage;
import pages.dialog.CommonDialog;
import reports.ExtentReportManager;


import java.util.UUID;

import static constants.BaseURL.BASE_URL;

public class Register01_Verify_Register_Successfully extends BaseTest {

    @Test(description = "Verify that user can register successfully with valid information")
    public void Register01_Register_Successfully() {
        UUID uuid = UUID.randomUUID();

        String email = uuid + "@example.com"; // unique
        System.out.println(email);
        String fullName = "John John";
        String password = "123456cba";
        String phoneNumber = "0965471252";
        String birthday = "20/10/1999";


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
        registerPage.enterFullName(fullName);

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

//        //Step 8: Enter gender
//        System.out.println("Step 8: Enter gender");
//        registerPage.enterGender("Nam");

        //Step 8: Click 'Đăng Ky' button
        LOG.info("Step 8: Click 'Đăng Ky' button");
        ExtentReportManager.info("Step 8: Click 'Đăng Ky' button");
        registerPage.clickRegister();

        //VP: Check 'Dang Ky Thanh Cong' message display
        LOG.info("VP: Check 'Dang Ky Thanh Cong' message display");
        ExtentReportManager.info("VP: Check 'Dang Ky Thanh Cong' message display");
        CommonDialog dialog = new CommonDialog(driver);
        String recordedMsg = dialog.getTextMessage();
        Assert.assertEquals(recordedMsg, "Đăng ký thành công", "Incorrect register message !");
        dialog.waitDialogDisappear();

    }
}
