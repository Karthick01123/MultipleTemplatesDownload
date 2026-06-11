package com.pages;

import com.base.BaseClass;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BaseClass {

    WebDriver driver;

    public HomePage(WebDriver driver) {

        this.driver = driver;
    }

    public void acceptCookies() {

        try {

            WebElement cookieHost =
                    driver.findElement(
                    By.cssSelector("cookie-banner"));

            SearchContext shadow =
                    cookieHost.getShadowRoot();

            WebElement acceptBtn =
                    shadow.findElement(
                    By.cssSelector("#accept-all-btn"));

            jsExecutor(acceptBtn);
        }

        catch(Exception e) {

            e.printStackTrace();
        }
    }

    public void skipTour() {

        try {

            WebElement skipBtn =
                    driver.findElement(
                    By.xpath(
                    "//button[text()='Skip tour']"));

            elementClick(skipBtn);
        }

        catch(Exception e) {

        }
    }
}