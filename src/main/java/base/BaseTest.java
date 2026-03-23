package base;

import drivers.DriverFactory;
import drivers.DriverManager;
import drivers.DriverManagerFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import reports.ExtentReportManager;

import java.lang.reflect.Method;


import static constants.BaseURL.BASE_URL;

public class BaseTest {

    protected final Logger LOG = LogManager.getLogger(getClass());

    @BeforeSuite
    public void beforeSuite() {
        ExtentReportManager.initializeExtentReports(); // khoi tao extentreport manager
    }

    @BeforeTest
    @Parameters({"browser"})
    public void setup(@Optional("chrome") String browser) throws Exception {
        LOG.info("[Thread-" + Thread.currentThread().threadId() + "] Setup executed...");
        DriverManager driverManager = DriverManagerFactory.getDriverManager(browser);
        driverManager.createDriver();
        WebDriver driver = driverManager.getDriver();
        DriverFactory.setDriver(driver);
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void beforeMethod(Method method) {
        ExtentReportManager.createTest(method.getName());
        WebDriver driver = DriverFactory.getDriver();
        driver.get(BASE_URL);
    }

    @AfterMethod
    public void afterMethod(ITestResult result) {
        LOG.info("Test completed");
        if (result.getStatus() == ITestResult.FAILURE) {
            ExtentReportManager.captureScreenshot(DriverFactory.getDriver(), result.getMethod().getMethodName());
            ExtentReportManager.fail(result.getThrowable().toString());
        }
//        Clear toàn bộ state
        WebDriver driver = DriverFactory.getDriver();
        driver.manage().deleteAllCookies();
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear();");
        ((JavascriptExecutor) driver).executeScript("window.sessionStorage.clear();");
        driver.get("about:blank"); // reset context
    }

    @AfterTest
    public void teardown() {
        LOG.info("Teardown executed...");
        WebDriver driver = DriverFactory.getDriver();
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void afterSuite() {
        ExtentReportManager.flushReports(); // tong ket report
    }
}
