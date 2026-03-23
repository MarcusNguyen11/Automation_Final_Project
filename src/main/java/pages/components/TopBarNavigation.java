package pages.components;

import base.BasePage;
import constants.WaitTimeOut;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

public class TopBarNavigation extends BasePage {

    private By byLnkLoginorRegister = By.xpath("//img[@class='h-10']/..");
    private By byLnkRegister = By.xpath("//button[text()='Đăng ký']");
    private By byLnkLogin = By.xpath("//button[text()='Đăng nhập']");
    private By byUserInfor = By.xpath("//img[@class='w-10 h-10 rounded-full object-cover']");
    private By byBtnLogout = By.xpath("//button[text()='Sign out']");
    private By byLnkDashboard = By.xpath("//a[text()='Dashboard']");

    public TopBarNavigation(WebDriver driver) {
        super(driver);
    }


    public void navigateResgisterPage() {
        click(byLnkLoginorRegister);
        click(byLnkRegister);
    }

    public void navigateLoginPage() {
        waitForPresentOfElementLocated(byLnkLoginorRegister, WaitTimeOut.DEFAULT_TIMEOUT);
        click(byLnkLoginorRegister);
        click(byLnkLogin);
    }

    public void navigateLogout() {
        click(byUserInfor);
        click(byBtnLogout);
    }

    public void waitUserInformationAppear () {
        waitForPresentOfElementLocated(byUserInfor, WaitTimeOut.DEFAULT_TIMEOUT);
    }

    public void navigateDashBoard() {
        waitForPresentOfElementLocated(byUserInfor, WaitTimeOut.DEFAULT_TIMEOUT);
        click(byUserInfor);
        click(byLnkDashboard);
    }

    public boolean isLogoutLinkDisplayed() {
        try {
            return waitForVisibilityOfElementLocated(byBtnLogout, WaitTimeOut.MEDIUM_TIMEOUT).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
