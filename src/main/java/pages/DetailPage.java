package pages;

import constants.WaitTimeOut;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DetailPage extends CommonPage{

    private By byBtnBooking = By.xpath("//button[text() = 'Đặt phòng']");

    public DetailPage(WebDriver driver) {
        super(driver);
    }

    public void clickButtonBooking () throws InterruptedException {
        WebElement btnBooking = waitForPresentOfElementLocated(byBtnBooking, WaitTimeOut.DEFAULT_TIMEOUT);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", btnBooking);
        Thread.sleep(3000);
        click(byBtnBooking);
    }

}
