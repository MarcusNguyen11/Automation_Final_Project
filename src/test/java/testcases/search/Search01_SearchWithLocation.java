package testcases.search;

import base.BaseTest;
import drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchPage;
import reports.ExtentReportManager;
import utils.ExcelUtils;

import static constants.BaseURL.BASE_URL;

public class Search01_SearchWithLocation extends BaseTest {

    @DataProvider(name = "locationData")
    public Object[][] getLocationData() {
        return ExcelUtils.getData("src/test/resources/DataTest/locations.xlsx", "Sheet1");
    }

    @Test(dataProvider = "locationData", description = "Search With Location and Verify Search Success")
    public void Search01_SearchWithLocations(String locationName) throws InterruptedException {

            System.out.println("Running with location:  " + locationName);
            WebDriver driver = DriverFactory.getDriver();
            HomePage homePage = new HomePage(driver);
            SearchPage searchPage = new SearchPage(driver);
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

            //Step 5: Verify Search Success
            LOG.info("Step 5: Verify Search Success");
            ExtentReportManager.info("Step 5: Verify Search Success");
            Assert.assertTrue(searchPage.getInformationFromSearchResult().contains(locationName));
    }
}
