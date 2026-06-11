package com.practicetestautomationPOM.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;
import com.practicetestautomationPOM.Pages.LoginPractiseTest;

import Helper.BrowserFactory;

public class ExecuteLoginPage {
    
    @Test
    public void CheckValidUser() {

        WebDriver driver = BrowserFactory.BrowserOptions("chrome", "https://practicetestautomation.com/practice-test-login/");

        LoginPractiseTest loginPage = PageFactory.initElements(driver, LoginPractiseTest.class);
        loginPage.Easy_Cal("student", "Password123");

    }
}