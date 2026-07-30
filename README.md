# Swag Labs Automation Framework

Selenium WebDriver + TestNG automation framework for https://www.saucedemo.com/,
built using the Page Object Model (POM) and Data-Driven Testing (JSON).

## Project Structure

```
SwagLabsAutomation/
├── pom.xml
├── testng.xml
└── src
    ├── main/java
    │   ├── pages
    │   │   ├── LoginPage.java
    │   │   └── InventoryPage.java
    │   └── utils
    │       └── DataDriven.java
    └── test
        ├── java
        │   ├── base
        │   │   └── BaseTest.java
        │   └── tests
        │       ├── LoginTest.java
        │       └── InventoryTest.java
        └── resources
            └── testData.json
```

## Requirements

- Java 11+
- Maven 3.6+
- Google Chrome installed (ChromeDriver is auto-managed by WebDriverManager)

## How to Run

```bash
mvn clean test
```

This runs `testng.xml`, which executes `LoginTest` and `InventoryTest`.

## Test Scenarios Covered

1. **Verify Successful Login** – valid credentials from JSON → redirected to `/inventory.html`.
2. **Verify Invalid Login** – invalid credentials from JSON → error: "Username and password do not match".
3. **Verify Login Without Password** – valid username, empty password → error: "Password is required".
4. **Verify Inventory Page Elements** – after login, checks page title ("Swag Labs"), cart icon visibility, and 6 products displayed.

## Notes

- All test data is loaded from `src/test/resources/testData.json` via `DataDriven.jsonReader()`.
- Explicit waits (`WebDriverWait`) are used throughout — no `Thread.sleep()`.
- Chrome runs maximized by default; uncomment the headless option in `BaseTest.java` to run headless (e.g. in CI).
