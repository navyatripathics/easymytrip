package com.navya.mmt;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MMTFlightSearch {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    private static final Logger log =
            LogManager.getLogger(MMTFlightSearch.class);

    @BeforeTest
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.geolocation", 2);

        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-geolocation");
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        js = (JavascriptExecutor) driver;

        log.info("Browser Launched Successfully");
    }

    @Test
    public void searchFlightTest() throws Exception {

        openWebsite();

        selectGoa();

        openCalendar();

        closeCalendar();

        clickSearch();

        verifySearchResult();
    }

    public void openWebsite() {

        driver.get("https://www.easemytrip.com");

        log.info("Website Opened Successfully");
    }

    public void selectGoa() throws Exception {

        wait.until(ExpectedConditions
                .elementToBeClickable(By.id("Editbox13_show")))
                .click();

        Thread.sleep(2000);

        js.executeScript(
                "var el=document.activeElement;" +
                "el.value='Goa';" +
                "el.dispatchEvent(new Event('input',{bubbles:true}));");

        Thread.sleep(2000);

        WebElement goa = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("spnGoa")));

        js.executeScript("arguments[0].click();", goa);

        log.info("Goa Selected Successfully");
    }

    public void openCalendar() throws Exception {

        WebElement calendar = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("ddate")));

        js.executeScript("arguments[0].click();", calendar);

        Thread.sleep(2000);

        log.info("Calendar Opened Successfully");
    }

    public void closeCalendar() throws Exception {

        js.executeScript("document.body.click();");

        Thread.sleep(2000);

        log.info("Calendar Closed Successfully");
    }

    public void clickSearch() {

        WebElement searchBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Search')]")));

        js.executeScript("arguments[0].click();", searchBtn);

        log.info("Search Button Clicked Successfully");
    }

    public void verifySearchResult() throws Exception {

        Thread.sleep(2000);

        String currentUrl = driver.getCurrentUrl();

        log.info("Final URL : " + currentUrl);

        Assert.assertTrue(
                currentUrl.contains("flight")
                        || currentUrl.contains("search")
                        || currentUrl.contains("results"),
                "Flight Search Failed");

        log.info("Flight Search Successful");
    }

    @AfterTest
    public void tearDown() {

        if (driver != null) {

            driver.quit();

            log.info("Browser Closed Successfully");
        }
    }
}