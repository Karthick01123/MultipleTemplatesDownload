package com.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.base.BaseClass;

public class PlacePage extends BaseClass {

    WebDriver driver;

    public PlacePage(WebDriver driver) {

        this.driver = driver;
    }

    public void acceptCookies() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                    driver,
                    Duration.ofSeconds(20));

            WebElement cookieHost =
                    wait.until(
                    ExpectedConditions
                    .presenceOfElementLocated(
                    By.cssSelector(
                    "cookie-banner")));

            SearchContext shadowRoot =
                    cookieHost.getShadowRoot();

            WebElement acceptBtn =
                    shadowRoot.findElement(
                    By.cssSelector(
                    "#accept-all-btn"));

            jsExecutor(acceptBtn);

            wait.until(
                    ExpectedConditions
                    .invisibilityOf(
                    cookieHost));

            System.out.println(
            "Cookie banner accepted");
        }

        catch(Exception e) {

            System.out.println(
            "Cookie banner not displayed");
        }
    }

    public void skipTour() {

        try {

            WebElement skipTour =
                    find(By.xpath(
                    "//button[normalize-space()='Skip tour']"));

            jsExecutor(skipTour);

        }

        catch(Exception e) {

            System.out.println(
            "Tour popup not displayed");
        }
    }

    public void skipPopup() {

        try {

            WebElement skip =
                    find(By.xpath(
                    "//button[normalize-space()='Skip']"));

            jsExecutor(skip);

        }

        catch(Exception e) {

            System.out.println(
            "Education popup not displayed");
        }
    }

    public SearchContext getToolbarShadowRoot() {

        try {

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

            System.out.println(
                    "TOOLBAR LOADED");

            return toolbarHost.getShadowRoot();
        }

        catch(Exception e) {

            e.printStackTrace();

            Assert.fail(
                    "TOOLBAR NOT LOADED");

            return null;
        }
    }

    public void clickPlace() {

        SearchContext shadow =
                getToolbarShadowRoot();

        WebElement productMenu =
                shadow.findElement(
                By.cssSelector("#product-menu"));

        jsExecutor(productMenu);

        WebElement place =
                shadow.findElement(
                By.cssSelector(
                "button[data-product='Place']"));

        jsExecutor(place);
    }

    public void clickKellyEducation() {

        SearchContext shadow =
                getToolbarShadowRoot();

        WebElement education =
                shadow.findElement(
                By.cssSelector(
                "button[data-item-id*='Kelly Education']"));

        jsExecutor(education);
    }

    public void clickEducationAssets() {

        SearchContext shadow =
                getToolbarShadowRoot();

        List<WebElement> labels =
                shadow.findElements(
                By.cssSelector(
                "span.c-navigation__label"));

        for(WebElement label : labels) {

            if(label.getText().trim()
                    .equalsIgnoreCase(
                    "Education Assets")) {

                jsExecutor(label);

                break;
            }
        }
    }

    public void navigateToEducationAssets() {

        acceptCookies();

        skipTour();

        clickPlace();

        clickKellyEducation();

        clickEducationAssets();

        skipPopup();

        WebDriverWait wait =
                new WebDriverWait(
                driver,
                Duration.ofSeconds(40));

        try {

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(
                    "input[placeholder='Type your search…']")));

            System.out.println(
                    "Education Assets page loaded");

        }

        catch(Exception e) {

            takeScreenShot(
                    "EducationAssetsLoadFailure");

            System.out.println(
                    "Current URL : "
                    + driver.getCurrentUrl());

            throw e;
        }
    }
}