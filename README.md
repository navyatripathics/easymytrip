# EaseMyTrip Flight Search Automation

## Project Overview

This project automates the flight search functionality of the EaseMyTrip website using Selenium WebDriver, Java, TestNG, and Log4j.

The automation performs the following actions:

* Launches Chrome Browser
* Opens EaseMyTrip website
* Selects Goa as destination
* Opens Calendar
* Closes Calendar without selecting a date
* Clicks Search Button
* Verifies successful flight search execution
* Generates execution logs

---

## Tech Stack

* Java 17
* Selenium WebDriver 4.21.0
* TestNG 7.10.2
* Log4j2 2.23.1
* Maven
* Eclipse IDE
* Google Chrome

---

## Project Structure

```text
mmt-flight-search-automation
│
├── src/test/java
│   └── com.navya.mmt
│       └── MMTFlightSearch.java
│
├── src/test/resources
│   └── log4j2.xml
│
├── testng.xml
│
├── pom.xml
│
└── README.md
```

---

## Test Scenario

### Objective

Validate that a user can search for flights after interacting with the destination and calendar fields.

### Steps

1. Launch Chrome Browser
2. Open EaseMyTrip website
3. Select destination city as Goa
4. Open Calendar
5. Close Calendar popup
6. Click Search button
7. Verify navigation to search results page

---

## Challenges Faced

### 1. Browser Location Popup

**Issue**

Chrome location permission popup interrupted automation.

**Solution**

Blocked geolocation permissions using ChromeOptions.

```java
prefs.put("profile.default_content_setting_values.geolocation", 2);
```

---

### 2. Browser Notification Popup

**Issue**

Notification popups covered webpage elements.

**Solution**

Disabled browser notifications.

```java
options.addArguments("--disable-notifications");
```

---

### 3. Calendar Popup Blocking Search Button

**Issue**

Calendar remained open and prevented interaction with Search button.

**Solution**

Closed calendar by clicking on a blank area of the page.

```java
js.executeScript("document.body.click();");
```

---

### 4. Dynamic Locator Issue

**Issue**

Goa destination locator changed and caused TimeoutException.

**Solution**

Used explicit waits and re-inspected webpage locators.

---

## Logging

Log4j2 is used for execution logging.

Sample Log Output:

```text
Browser Launched Successfully
Website Opened Successfully
Goa Selected Successfully
Calendar Opened Successfully
Calendar Closed Successfully
Search Button Clicked Successfully
Flight Search Successful
Browser Closed Successfully
```

---

## How to Run

### Clone Repository

```bash
git clone <repository-url>
```

### Open Project

Import project into Eclipse as Maven Project.

### Execute Test

Run:

```text
testng.xml
```

or execute:

```bash
mvn test
```

---

## Expected Result

The automation should:

* Successfully launch the website
* Perform flight search actions
* Validate successful navigation
* Generate execution logs

---

## Future Enhancements

* Allure Reporting
* Extent Reports
* Screenshot Capture on Failure
* Data Driven Testing
* Jenkins CI/CD Integration
* Cross Browser Testing

---



Automation Testing | Selenium | Java | TestNG | Data Analytics
