package com.pages;

import java.time.Duration;
//import java.util.List;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.base.BaseClass;

public class TemplateSearchPage extends BaseClass {

    WebDriver driver;

    public TemplateSearchPage(WebDriver driver) {

        this.driver = driver;
    }

    // SEARCH TEMPLATE
    public void searchTemplate(
            String templateName) {

        WebDriverWait wait =
                new WebDriverWait(
                driver,
                Duration.ofSeconds(20));

        WebElement searchBox =
                wait.until(
                ExpectedConditions
                .visibilityOfElementLocated(
                By.cssSelector(
                "input[placeholder='Type your search…']")));

        jsExecutor(searchBox);

        searchBox.clear();

        searchBox.sendKeys(
                templateName);

        searchBox.sendKeys(
                Keys.ENTER);

        System.out.println(
        "Template searched successfully");
    }
    
    // SELECT TEMPLATE
    public void selectTemplate(
            String templateName) {

        WebDriverWait wait =
                new WebDriverWait(
                driver,
                Duration.ofSeconds(30));

        WebElement templateCard =
                wait.until(
                ExpectedConditions
                .visibilityOfElementLocated(
                By.xpath(
                "//h3[normalize-space()='"
                + templateName
                + "']")));

        scrollIntoView(
                templateCard);

        new Actions(driver)
                .moveToElement(
                templateCard)
                .perform();

        WebElement checkbox =
                wait.until(
                ExpectedConditions
                .presenceOfElementLocated(
                By.xpath(
                "//h3[normalize-space()='"
                + templateName
                + "']/ancestor::*[contains(@class,'asset-card') or contains(@data-testid,'asset-card')]//input[contains(@data-testid,'checkbox')]")));

        jsExecutor(
                checkbox);

        System.out.println(
        "Template selected successfully");
    }
  //CLEAR SEARCH
    public void clearSearch() {

        takeScreenShot("BeforeClearSearch");

        List<WebElement> searchBoxes =
                driver.findElements(
                By.cssSelector(
                "input[placeholder='Type your search…']"));

        System.out.println(
                "Search boxes found : "
                + searchBoxes.size());

        if(searchBoxes.size() > 0) {

            WebElement searchBox =
                    searchBoxes.get(0);

            searchBox.sendKeys(
                    Keys.CONTROL + "a");

            searchBox.sendKeys(
                    Keys.DELETE);

            System.out.println(
                    "Search cleared successfully");
        }

        else {

            Assert.fail(
                    "Search box not found after closing preview");
        }
    }
    // CLEAR SEARCH FILTER
    public void clearSearchFilter() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(20));

            WebElement removeButton =
                    wait.until(
                    ExpectedConditions.elementToBeClickable(
                    By.xpath(
                    "//button[contains(@class,'c-tag__remove')]")));

            removeButton.click();

            System.out.println(
                    "Search filter removed successfully");

        }

        catch(Exception e) {

            takeScreenShot(
                    "ClearSearchFailure");

            Assert.fail(
                    "Unable to clear search filter : "
                    + e.getMessage());
        }
    }
 // COMPLETE DOWNLOAD FLOW
    public void downloadTemplate() throws InterruptedException {

        clickPlusButton();

        clickContinue();

        clickDownload();

        Thread.sleep(2000);

        selectDownloadOption();

        // Wait for download to start/complete
        Thread.sleep(10000);
    }
    // CLICK PLUS BUTTON
    public void clickPlusButton() {

        WebDriverWait wait =
                new WebDriverWait(
                driver,
                Duration.ofSeconds(40));

        By plusButtonLocator =
                By.xpath(
                "//button[@data-testid='place-dam-archive-sidebar-button-create-new-chili-template']");

        WebElement plusButton =
                wait.until(
                ExpectedConditions
                .visibilityOfElementLocated(
                plusButtonLocator));

        ((JavascriptExecutor) driver)
                .executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                plusButton);

        wait.until(
                ExpectedConditions
                .elementToBeClickable(
                plusButton));

        jsExecutor(plusButton);

        System.out.println(
        "Plus button clicked successfully");
    }
    // CLICK CONTINUE IN IFRAME
    public void clickContinue() {

        WebDriverWait wait =
                new WebDriverWait(
                driver,
                Duration.ofSeconds(40));

        try {

            wait.until(driver ->
                    driver.findElements(
                    By.tagName("iframe"))
                    .size() > 0);

            System.out.println(
                    "Iframes found : "
                    + driver.findElements(
                    By.tagName("iframe")).size());

            driver.switchTo().frame(0);

            WebElement continueBtn =
                    wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                    By.xpath(
                    "//button[normalize-space()='Continue']")));

            ((JavascriptExecutor) driver)
                    .executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    continueBtn);

            ((JavascriptExecutor) driver)
                    .executeScript(
                    "arguments[0].click();",
                    continueBtn);

            System.out.println(
                    "Continue clicked successfully");

            driver.switchTo().defaultContent();

        }

        catch(Exception e) {

            takeScreenShot(
                    "ContinueButtonFailure");

            System.out.println(
                    "Iframe count : "
                    + driver.findElements(
                    By.tagName("iframe")).size());

            e.printStackTrace();

            driver.switchTo().defaultContent();

            Assert.fail(
                    "Unable to click Continue button : "
                    + e.getMessage());
        }
    }
    // CLICK DOWNLOAD BUTTON
    public void clickDownload() {

        try {

            System.out.println("Looking for Download button...");

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(30));

            WebElement downloadButton =
                    wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(
                    "button.c-button.c-button--tertiary.c-button--expandable.c-button--expanded")));

            ((JavascriptExecutor) driver)
                    .executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    downloadButton);

            ((JavascriptExecutor) driver)
                    .executeScript(
                    "arguments[0].click();",
                    downloadButton);

            System.out.println(
                    "Download button clicked successfully");
        }

        catch(Exception e) {

            takeScreenShot(
                    "DownloadButtonFailure");

            e.printStackTrace();

            Assert.fail(
                    "Unable to click Download button : "
                    + e.getMessage());
        }
    }

    // SELECT PDF OR PNG
    public void selectDownloadOption() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(30));

            WebElement option =
                    wait.until(
                    ExpectedConditions.elementToBeClickable(
                    By.xpath(
                    "//button[contains(@class,'c-dropdown__link')][.//span[contains(text(),'.pdf') or contains(text(),'.png')]]")));

            ((JavascriptExecutor) driver)
                    .executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    option);

            ((JavascriptExecutor) driver)
                    .executeScript(
                    "arguments[0].click();",
                    option);

            System.out.println(
                    "Download option selected successfully");
        }

        catch(Exception e) {

            takeScreenShot(
                    "DownloadOptionFailure");

            e.printStackTrace();

            Assert.fail(
                    "Failed to select download option : "
                    + e.getMessage());
        }
    }
    // CLOSE PREVIEW
    public void closePreview() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(20));

            WebElement closeButton =
                    wait.until(
                    ExpectedConditions.elementToBeClickable(
                    		By.xpath("//button[.//span[normalize-space()='Cancel']]")));

            ((JavascriptExecutor) driver)
                    .executeScript(
                    "arguments[0].click();",
                    closeButton);

            System.out.println(
                    "Preview closed successfully");
        }

        catch(Exception e) {

            takeScreenShot(
                    "ClosePreviewFailure");

            Assert.fail(
                    "Unable to close preview : "
                    + e.getMessage());
        }
    }
    
    
    // DOWNLOAD MULTIPLE TEMPLATES
    public void downloadMultipleTemplates(
            List<String> templates,
            PlacePage placePage)
            throws InterruptedException {

        for(String template : templates) {

            searchTemplate(template);

            selectTemplate(template);

            downloadTemplate();
         // Wait for download to start/complete
            Thread.sleep(10000);

            closePreview();
            
            clearSearchFilter();

            //placePage.navigateToEducationAssets();
        }
    
    }
}