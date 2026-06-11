package com.tests;

import java.util.List;
import java.util.Properties;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.base.BaseClass;
import com.pages.HomePage;
import com.pages.LoginPage;
import com.pages.PlacePage;
import com.pages.TemplatePage;
import com.pages.TemplateSearchPage;
import com.utilities.ConfigReader;
import com.utilities.ExcelUtil;

public class PapirflyAutomationTest extends BaseClass {

    Properties prop;

    @BeforeMethod
    public void setup() throws Exception {

        prop = ConfigReader.getProperties();

        launchBrowser(
                prop.getProperty("browser"));

        getUrl(
                prop.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {

        browserTermination();
    }

    @Test
    public void verifyPlaceAndProduceDownloads()
            throws Exception {

        String[] loginData =
                ExcelUtil.getLoginData();

        LoginPage loginPage =
                new LoginPage(driver);

        HomePage homePage =
                new HomePage(driver);

        PlacePage placePage =
                new PlacePage(driver);

        TemplateSearchPage templateSearchPage =
                new TemplateSearchPage(driver);

        TemplatePage templatePage =
                new TemplatePage(driver);

        // LOGIN

        loginPage.login(
                loginData[0],
                loginData[1]);

        homePage.acceptCookies();

        homePage.skipTour();

        // ==========================
        // PLACE DOWNLOADS
        // ==========================

        List<String> placeTemplates =
                ExcelUtil.getTemplateNames(
                "PlaceTemplates");

        placePage.navigateToEducationAssets();

        templateSearchPage
                .downloadMultipleTemplates(
                placeTemplates,
                placePage);

        System.out.println(
                "PLACE DOWNLOADS COMPLETED");

        // ==========================
        // PRODUCE DOWNLOADS
        // ==========================

     // ==========================
     // PRODUCE DOWNLOADS
     // ==========================

     templatePage.openTemplates();

     List<String[]> produceData =
             ExcelUtil.getProduceData();

     for(int i = 0; i < produceData.size(); i++) {

         String[] row =
                 produceData.get(i);

         String templateName =
                 row[0];

         String documentName =
                 row[1];

         templatePage.searchTemplate(
                 templateName);

         templatePage.waitForTemplateToAppear(
                 templateName);

         templatePage.selectTemplate(
                 templateName);

         String parentWindow =
                 driver.getWindowHandle();

         templatePage.createDocument();

         templatePage.selectStencilVersion();

         templatePage.switchToNewTab();

         templatePage.saveDocument(
                 documentName);

         templatePage.switchToParentTab(
                 parentWindow);

         templatePage.downloadFile();
         //Thread.sleep(5000);

         templatePage.waitForDownloadedFile( documentName);

         if(i < produceData.size() - 1) {

             templatePage.closeTemplatePreview();

             templatePage.waitForSearchBoxToBeReady();

             templatePage.clearSearch();

             templatePage.waitForSearchBoxToBeReady();
         }

     System.out.println(
             "PRODUCE DOWNLOADS COMPLETED");
     }
}
}