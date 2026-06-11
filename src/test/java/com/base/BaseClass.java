package com.base;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//import org.junit.Assert;
import org.testng.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BaseClass {

    public static WebDriver driver;

    // LAUNCH BROWSER
    protected static WebDriver launchBrowser(
            String browserName) {

        try {

        	if(browserName.equalsIgnoreCase("chrome")) {

        	    ChromeOptions options = new ChromeOptions();

        	    if("true".equals(System.getProperty("docker"))) {

        	        options.addArguments("--headless=new");
        	        options.addArguments("--no-sandbox");
        	        options.addArguments("--disable-dev-shm-usage");
        	        options.addArguments("--window-size=1920,1080");
        	    }

        	    driver = new ChromeDriver(options);
        	}

            else if(browserName.equalsIgnoreCase("firefox")) {

                driver = new FirefoxDriver();
            }

            else if(browserName.equalsIgnoreCase("edge")) {

                driver = new EdgeDriver();
            }

        }

        catch(Exception e) {

            Assert.fail(
            "Browser Launch Failed");
        }

        driver.manage().window().maximize();

        driver.manage().timeouts()
        .implicitlyWait(Duration.ofSeconds(10));

        return driver;
    }

    // OPEN URL
    protected static void getUrl(String url) {

        driver.get(url);
    }

    // WAIT FOR ELEMENT
    protected static WebElement find(By locator) {

        WebDriverWait wait =
                new WebDriverWait(
                driver,
                Duration.ofSeconds(15));

        return wait.until(
                ExpectedConditions
                .visibilityOfElementLocated(locator));
    }

    // CLICK
    protected static void elementClick(
            WebElement element) {

        waitForElement(element);

        element.click();
    }
    
 // CHECKBOX
    protected static void checkbox(
            WebElement checkboxElement) {

        try {

            waitForElement(
                    checkboxElement);

            scrollIntoView(
                    checkboxElement);

            if(!checkboxElement.isSelected()) {

                try {

                    checkboxElement.click();
                }

                catch(Exception e) {

                    jsExecutor(
                            checkboxElement);
                }
            }
        }

        catch(Exception e) {

            e.printStackTrace();

            Assert.fail(
            "Checkbox Selection Failed");
        }
    }

    // SEND KEYS
    protected static void sendKey(
            WebElement element,
            String value) {

        waitForElement(element);

        element.clear();

        element.sendKeys(value);
    }

    // WAIT
    protected static void waitForElement(
            WebElement element) {

        WebDriverWait wait =
                new WebDriverWait(
                driver,
                Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions
                .visibilityOf(element));
    }

    // JS CLICK
    protected static void jsExecutor(
            WebElement element) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
        "arguments[0].click()",
        element);
    }

    // WINDOW HANDLES
    protected static void windowHandles(
            int num) {

        List<String> windows =
                new ArrayList<>(
                driver.getWindowHandles());

        driver.switchTo()
              .window(windows.get(num));
    }

    // SCREENSHOT
    
    protected static String takeScreenShot() {

        Date currentDate =
                new Date();

        String fileName =
                currentDate.toString()
                .replace(" ", "_")
                .replace(":", "_");

        return takeScreenShot(fileName);
    }
    
    protected static String takeScreenShot(
            String fileName) {

        try {

            if(driver == null) {

                return null;
            }

            if(driver.getWindowHandles().isEmpty()) {

                return null;
            }

            File src =
                    ((TakesScreenshot) driver)
                    .getScreenshotAs(
                    OutputType.FILE);

            File folder =
                    new File("screenshots");

            if(!folder.exists()) {

                folder.mkdirs();
            }

            File dest =
                    new File(
                    "screenshots/"
                    + fileName
                    + ".png");

            FileHandler.copy(src, dest);

            System.out.println(
                    "Screenshot Saved");

            return dest.getAbsolutePath();
        }

        catch(Exception e) {

            System.out.println(
                    "Screenshot Failed");

            return null;
        }
    }

    // SCROLL
    protected static void scrollIntoView(
            WebElement element) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
        "arguments[0].scrollIntoView(true)",
        element);
    }

    // ALERT
    protected static void handleAlert(
            String action) {

        Alert alert =
                driver.switchTo().alert();

        if(action.equalsIgnoreCase("ok")) {

            alert.accept();
        }

        else {

            alert.dismiss();
        }
    }

    // CLOSE BROWSER
    protected static void browserTermination() {

        if(driver != null) {

            driver.quit();
        }
    }
}