package com.pages;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.base.BaseClass;

public class TemplatePage extends BaseClass {

    WebDriver driver;

    public TemplatePage(WebDriver driver) {

        this.driver = driver;
    }

    public void openTemplates() {

        WebDriverWait wait =
                new WebDriverWait(
                driver,
                Duration.ofSeconds(30));

        WebElement toolbarHost =
                wait.until(
                ExpectedConditions
                .visibilityOfElementLocated(
                By.cssSelector(
                "web-toolbar[placeholder='true']")));

        SearchContext shadow =
                toolbarHost.getShadowRoot();

        WebElement productMenu =
                wait.until(driver -> {

                    WebElement element =
                            shadow.findElement(
                            By.cssSelector(
                            "#product-menu"));

                    return element.isDisplayed()
                            ? element
                            : null;
                });

        jsExecutor(productMenu);

        WebElement produce =
                wait.until(driver -> {

                    WebElement element =
                            shadow.findElement(
                            By.cssSelector(
                            "a[href*='produce']"));

                    return element.isDisplayed()
                            ? element
                            : null;
                });

        jsExecutor(produce);

        WebElement templates =
                wait.until(
                ExpectedConditions
                .elementToBeClickable(
                By.xpath(
                "//a[contains(@data-testid,'navigation-link-templates')]")));

        jsExecutor(templates);
    }

    public void searchTemplate(
            String templateName) {

        WebElement searchBox =
                find(
                By.cssSelector(
                "input[placeholder='Start searching...']"));

        searchBox.sendKeys(
                Keys.chord(
                Keys.CONTROL,
                "a"));

        searchBox.sendKeys(
                Keys.DELETE);

        searchBox.sendKeys(
                templateName);

        System.out.println(
                "Template searched successfully");
    }

    public void selectTemplate(
            String templateName) {

        try {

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
                    .pause(Duration.ofSeconds(5))
                    .perform();

            WebElement checkbox =
                    wait.until(
                    ExpectedConditions
                    .presenceOfElementLocated(
                    By.cssSelector(
                    "input[data-testid*='select-template-checkbox']")));

            scrollIntoView(
                    checkbox);

            wait.until(
                    ExpectedConditions
                    .visibilityOf(
                    checkbox));

            jsExecutor(
                    checkbox);

            System.out.println(
            "Template selected successfully");
        }

        catch(Exception e) {

            e.printStackTrace();

            Assert.fail(
            "Template Selection Failed");
        }
    }
 // CREATE DOCUMENT
    public void createDocument() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(30));

            WebElement newDocumentBtn =
                    wait.until(
                    ExpectedConditions
                    .elementToBeClickable(
                    By.xpath(
                    "//button[contains(@data-testid,'new-document-button')]")));

            scrollIntoView(newDocumentBtn);

            Thread.sleep(2000);

            Actions act =
                    new Actions(driver);

            act.keyDown(Keys.CONTROL)
               .click(newDocumentBtn)
               .keyUp(Keys.CONTROL)
               .build()
               .perform();

            System.out.println(
            "NEW DOCUMENT BUTTON CLICKED");

            Thread.sleep(5000);
        }

        catch(Exception e) {

            e.printStackTrace();

            System.out.println(
            "NEW DOCUMENT CLICK FAILED");

            Assert.fail(
            "NEW DOCUMENT CLICK FAILED");
        }
    }
 // SELECT STENCIL VERSION
    public void selectStencilVersion() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(20));

            WebElement selectBtn =
                    wait.until(
                    ExpectedConditions
                    .elementToBeClickable(
                    By.cssSelector(
                    "button[class=\"c-button c-button--primary\"]")));

            jsExecutor(selectBtn);

            System.out.println(
            "STENCIL VERSION SELECTED");
        }

        catch(Exception e) {

            e.printStackTrace();

            System.out.println(
            "STENCIL VERSION FAILED");

            Assert.fail(
            "STENCIL VERSION FAILED");
        }
    }

 // SWITCH TAB
    public void switchToNewTab() {

        try {

            Thread.sleep(5000);

            List<String> tabs =
                    new ArrayList<>(
                    driver.getWindowHandles());

            System.out.println(
            "TOTAL TABS : "
            + tabs.size());

            if(tabs.size() > 1) {

                driver.switchTo()
                      .window(tabs.get(1));

                System.out.println(
                "TAB SWITCHED");
            }

            else {

                System.out.println(
                "NEW TAB NOT OPENED");
            }
        }

        catch(Exception e) {

            e.printStackTrace();

            System.out.println(
            "TAB SWITCH FAILED");
        }
    }
    
 // SAVE DOCUMENT
    public void saveDocument(
            String documentName) {

        try {

            Thread.sleep(8000);

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(40));

            WebElement saveBtn =
                    wait.until(
                    ExpectedConditions
                    .presenceOfElementLocated(
                    By.xpath(
                    "//button[contains(@aria-label,'Save')]")));

            wait.until(
                    ExpectedConditions
                    .elementToBeClickable(
                    saveBtn));

            scrollIntoView(saveBtn);

            jsExecutor(saveBtn);

            Thread.sleep(3000);

            WebElement documentField =
                    wait.until(
                    ExpectedConditions
                    .visibilityOfElementLocated(
                    By.xpath(
                    "//input[@placeholder='Document name']")));

            documentField.clear();

            documentField.sendKeys(
                    documentName);

            Thread.sleep(2000);

            WebElement saveAndClose =
                    wait.until(
                    ExpectedConditions
                    .elementToBeClickable(
                    By.xpath(
                    "//button[contains(@aria-label,'Save and close')]")));

            jsExecutor(saveAndClose);

            System.out.println(
            "DOCUMENT SAVED");
        }

        catch(Exception e) {

            e.printStackTrace();

            System.out.println(
            "SAVE DOCUMENT FAILED");

            Assert.fail(
            "SAVE DOCUMENT FAILED");
        }
    }
    
 // SWITCH TO PARENT TAB
    public void switchToParentTab(
            String parentWindow) {

        driver.switchTo()
              .window(parentWindow);

        System.out.println(
        "SWITCHED TO PARENT TAB");
    }
    
 // DOWNLOAD FILE
    public void downloadFile() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(40));

            WebElement downloadBtn =
                    wait.until(
                    ExpectedConditions
                    .elementToBeClickable(
                    By.xpath(
                    "//button[contains(@data-testid,'download-button')]")));

            scrollIntoView(downloadBtn);

            jsExecutor(downloadBtn);

            System.out.println(
            "FILE DOWNLOADED");
        }

        catch(Exception e) {

            e.printStackTrace();

            System.out.println(
            "DOWNLOAD FAILED");

            Assert.fail(
            "DOWNLOAD FAILED");
        }
        
        
    }
    // CLOSE TEMPLATE PREVIEW
    
    public void closeTemplatePreview() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(20));

            WebElement closeBtn =
                    wait.until(
                    ExpectedConditions
                    .elementToBeClickable(
                    By.xpath(
                    "//button[@data-testid='close-sidebar-button']")));

            jsExecutor(closeBtn);

            System.out.println(
                    "TEMPLATE PREVIEW CLOSED");
        }

        catch(Exception e) {

            e.printStackTrace();

            System.out.println(
                    "TEMPLATE PREVIEW CLOSE FAILED");

            Assert.fail(
                    "TEMPLATE PREVIEW CLOSE FAILED");
        }
    }
    public void clearSearch() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(20));

            WebElement searchBox =
                    wait.until(
                    ExpectedConditions
                    .visibilityOfElementLocated(
                    By.cssSelector(
                    "input[placeholder='Start searching...']")));

            searchBox.sendKeys(
                    Keys.chord(
                    Keys.CONTROL,
                    "a"));

            searchBox.sendKeys(
                    Keys.DELETE);

            wait.until(driver ->
                    searchBox.getAttribute("value")
                    .trim()
                    .isEmpty());

            System.out.println(
                    "SEARCH CLEARED");
        }

        catch(Exception e) {

            e.printStackTrace();

            Assert.fail(
                    "SEARCH CLEAR FAILED");
        }
    }

    // WAIT FOR SEARCH BOX
    public void waitForSearchBoxToBeReady() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(20));

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(
                    "input[placeholder='Start searching...']")));

            System.out.println(
                    "SEARCH BOX READY");
        }

        catch(Exception e) {

            e.printStackTrace();

            Assert.fail(
                    "SEARCH BOX NOT READY");
        }
    }

    // WAIT FOR TEMPLATE
    public void waitForTemplateToAppear(
            String templateName) {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(30));

            wait.until(
                    ExpectedConditions
                    .visibilityOfElementLocated(
                    By.xpath(
                    "//h3[normalize-space()='"
                    + templateName
                    + "']")));

            System.out.println(
                    "TEMPLATE FOUND : "
                    + templateName);
        }

        catch(Exception e) {

            e.printStackTrace();

            Assert.fail(
                    "TEMPLATE NOT FOUND : "
                    + templateName);
        }
    }
    public void waitForDownloadedFile(
            String documentName) {

        try {

            String downloadPath =
                    System.getProperty("user.home")
                    + "\\Downloads\\";

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(20));

            wait.until(driver -> {

                File folder =
                        new File(downloadPath);

                File[] files =
                        folder.listFiles();

                if(files == null) {
                    return false;
                }

                for(File file : files) {

                    if(file.getName()
                            .contains(documentName)) {

                        return true;
                    }
                }

                return false;
            });

            System.out.println(
                    "DOWNLOAD VERIFIED : "
                    + documentName);
        }

        catch(Exception e) {

            e.printStackTrace();

            Assert.fail(
                    "DOWNLOAD VERIFICATION FAILED");
        }
    }
	/*
	 * public void waitForBrowserDownloadToComplete() {
	 * 
	 * try {
	 * 
	 * String downloadPath = System.getProperty("user.home") + "\\Downloads\\";
	 * 
	 * WebDriverWait wait = new WebDriverWait( driver, Duration.ofSeconds(30));
	 * 
	 * wait.until(driver -> {
	 * 
	 * File folder = new File(downloadPath);
	 * 
	 * File[] files = folder.listFiles();
	 * 
	 * if(files == null) { return false; }
	 * 
	 * for(File file : files) {
	 * 
	 * if(file.getName() .endsWith(".crdownload")) {
	 * 
	 * return false; } }
	 * 
	 * return true; });
	 * 
	 * System.out.println( "BROWSER DOWNLOAD COMPLETED"); }
	 * 
	 * catch(Exception e) {
	 * 
	 * e.printStackTrace();
	 * 
	 * Assert.fail( "DOWNLOAD NOT COMPLETED"); } }
	 */
   
    }