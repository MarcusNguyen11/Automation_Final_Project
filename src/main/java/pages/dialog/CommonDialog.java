package pages.dialog;

import base.BasePage;
import constants.WaitTimeOut;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CommonDialog extends BasePage {

    private By byLblMsgText = By.xpath("//div[@class='ant-message-notice-content']");
    private By byLblMsgNotLogin = By.xpath("//div[@class='ant-notification-notice-description']");
    private By byLblMsgErrorField = By.xpath("//div[@class='ant-form-item-explain-error']");
    private By byLblMsgLoginError = By.xpath("//p[@class='text-red-500 text-xs mt-1']");

    public CommonDialog(WebDriver driver) {
        super(driver);
    }

    public String getTextMessage() {
       return getText(byLblMsgText, WaitTimeOut.MEDIUM_TIMEOUT);
    }

    public String getTextMessageNotLogin() {
        return getText(byLblMsgNotLogin, WaitTimeOut.MEDIUM_TIMEOUT);
    }

    public String getTextMessageLoginError() {
        return getText(byLblMsgLoginError, WaitTimeOut.MEDIUM_TIMEOUT);
    }

    public String getTextMessageErrorField () {
        waitForPresentOfElementLocated(byLblMsgErrorField, WaitTimeOut.DEFAULT_TIMEOUT);
        return getText(byLblMsgErrorField, WaitTimeOut.DEFAULT_TIMEOUT);
    }

    public void waitDialogAppear() {
        waitForPresentOfElementLocated(byLblMsgText,WaitTimeOut.DEFAULT_TIMEOUT);
    }

    public void waitDialogDisappear() {
        waitForInvisibilityOfElementLocated(byLblMsgText, WaitTimeOut.DEFAULT_TIMEOUT);
    }

    public void waitDialogNotLoginDisappear() {
        waitForInvisibilityOfElementLocated(byLblMsgNotLogin, WaitTimeOut.DEFAULT_TIMEOUT);
    }

    public String getTextLatest() {
        return getTextAfterDisappear(byLblMsgText, WaitTimeOut.DEFAULT_TIMEOUT);
    }
}
