package pages;

import constants.WaitTimeOut;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends CommonPage{

    private By byLblLocation = By.xpath("//p[@class = 'text-sm']/..");
    private By byBtnSearch = By.xpath("//span[@aria-label = 'search']/..");

    public HomePage (WebDriver driver) {
        super(driver);
    }

    public void clickLocationOption () throws InterruptedException {
        WebElement LblLocation = waitForPresentOfElementLocated(byLblLocation, WaitTimeOut.DEFAULT_TIMEOUT);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", LblLocation);
        Thread.sleep(500);
        click(byLblLocation);
    }
    public void chooseLocationSuggesstion (String locationName) throws InterruptedException {
        By byLblLocationSuggestion = By.xpath(String.format("//h2[@class = 'font-bold' and normalize-space()='%s']", locationName));
        WebElement lblLocationName = waitForPresentOfElementLocated(byLblLocationSuggestion, WaitTimeOut.DEFAULT_TIMEOUT);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", lblLocationName);
        Thread.sleep(500);
        click(byLblLocationSuggestion);
    }

    public void chooseLocation (String locationName) throws InterruptedException {
        By byLblLocationName = By.xpath(String.format("//p[normalize-space()='%s']", locationName));
        WebElement lblLocationName = waitForPresentOfElementLocated(byLblLocationName, WaitTimeOut.DEFAULT_TIMEOUT);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", lblLocationName);
        Thread.sleep(500);
        click(byLblLocationName);
    }

    public void clickButtonSearch () throws InterruptedException {
        WebElement btnSearch = waitForPresentOfElementLocated(byBtnSearch, WaitTimeOut.DEFAULT_TIMEOUT);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", btnSearch);
        Thread.sleep(500);
        click(byBtnSearch);
    }
}
