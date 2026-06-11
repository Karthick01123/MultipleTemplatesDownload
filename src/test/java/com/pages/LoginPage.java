package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.base.BaseClass;

public class LoginPage
extends BaseClass {

    WebDriver driver;

    public LoginPage(
            WebDriver driver) {

        this.driver = driver;
    }

    By username =
            By.name("p_user_name");

    By password =
            By.name("p_password");

    By loginBtn =
            By.id("LOGIN-panel--login");

    public void login(
            String user,
            String pass) {

        sendKey(
        find(username),
        user);

        sendKey(
        find(password),
        pass);

        elementClick(
        find(loginBtn));
    }
}