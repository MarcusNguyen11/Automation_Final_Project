package pages;

import constants.WaitTimeOut;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchPage extends CommonPage{

    private By byTxtSearchInformation = By.xpath("//div[@class='py-12 space-y-3 h-auto']/p");
    private By byLblRoom = By.xpath("//div[@class = 'ant-card-body']");
    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public String getInformationFromSearchResult() {
        waitForPresentOfElementLocated(byTxtSearchInformation, WaitTimeOut.DEFAULT_TIMEOUT);
        WebElement txtSearchInfomation = driver.findElement(byTxtSearchInformation);
        return txtSearchInfomation.getText();
    }

    public void clickChooseRoom () throws InterruptedException {
        WebElement LblRoom = waitForPresentOfElementLocated(byLblRoom, WaitTimeOut.DEFAULT_TIMEOUT);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", LblRoom);
        Thread.sleep(500);
        click(byLblRoom);
    }
}
