package com.navya.mmt;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MMTFlightSearch {

    public static void main(String[] args) throws Exception {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");

        WebDriver driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.get("https://www.easemytrip.com");

        Thread.sleep(2000);

        System.out.println("Site Opened");

        // TO CITY
        driver.findElement(By.id("Editbox13_show")).click();

        Thread.sleep(2000);

        driver.findElement(By.id("Editbox13_show")).clear();

        driver.findElement(By.id("Editbox13_show")).sendKeys("Goa");

        System.out.println("Goa Typed");

        Thread.sleep(2000);

        driver.findElement(
                By.xpath("//*[contains(text(),'Dabolim Goa International Airport')]"))
                .click();

        System.out.println("Goa Selected");

        Thread.sleep(2000);

        // SEARCH BUTTON
        driver.findElement(
                By.xpath("//*[contains(text(),'SEARCH')]"))
                .click();

        System.out.println("Search Clicked");

        Thread.sleep(2000);

        String currentUrl = driver.getCurrentUrl();

        System.out.println("Current URL : " + currentUrl);

        if (currentUrl.contains("FlightList")) {
            System.out.println("Flight Search Successful");
        } else {
            System.out.println("Flight Search Failed");
        }

        Thread.sleep(2000);

        driver.quit();
    }
}