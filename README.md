# Selenium Automation Framework

A UI test automation framework developed with **Java, Selenium WebDriver, Maven, and TestNG**, following the Page Object Model (POM) design pattern.

The project automates login scenarios on [SauceDemo](https://www.saucedemo.com/) and demonstrates reusable automation components, explicit waits, and data-driven testing.

## Technologies

- Java 17
- Selenium WebDriver 4.36.0
- TestNG 7.11.0
- Maven
- Eclipse IDE

## Framework Features

- **Page Object Model (POM):** Separation of test logic, page elements, and reusable actions.
- **Driver Factory:** Browser initialization for Chrome, Firefox, and Edge.
- **Configuration Management:** External browser and URL configuration using `config.properties`.
- **Base Test:** Reusable browser setup and teardown using TestNG annotations.
- **Reusable Actions:** Centralized methods for clicking, typing, retrieving text, and checking element visibility.
- **Explicit Waits:** Synchronization using `WebDriverWait` and `ExpectedConditions`.
- **Data-Driven Testing:** TestNG `@DataProvider` to execute multiple login scenarios using a single test method.
- **Assertions:** Validation of successful and unsuccessful login behavior.

## Project Structure

```text
AutomationFramework/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/michel/framework/
│   │           ├── factory/
│   │           │   └── DriverFactory.java
│   │           ├── pages/
│   │           │   ├── BasePage.java
│   │           │   ├── LoginPage.java
│   │           │   └── InventoryPage.java
│   │           └── utils/
│   │               └── ConfigReader.java
│   │
│   └── test/
│       ├── java/
│       │   └── com/michel/framework/test/
│       │       ├── BaseTest.java
│       │       ├── LoginTest.java
│       │       ├── LoginErrorTest.java
│       │       └── LoginDataProviderTest.java
│       │
│       └── resources/
│           └── config.properties
│
├── .gitignore
├── pom.xml
└── README.md
```

## Automated Test Scenarios

The current implementation covers the following login scenarios:

| Scenario | Expected result |
|---|---|
| Valid username and password | Successful login |
| Valid username and incorrect password | Login rejected |
| Non-existing username | Login rejected |
| Empty username and password | Username validation error |
| Valid username and empty password | Password validation error |

The data-driven tests use a TestNG `@DataProvider` to supply credentials and expected results to a single test method.

## Configuration

Browser and application URL are configured in `src/test/resources/config.properties`.

Example:

```properties
browser=chrome
url=https://www.saucedemo.com/
```

Supported browsers:

- Chrome
- Firefox
- Edge

## How to Run

1. Clone the repository:

```bash
git clone YOUR_REPOSITORY_URL
```

2. Import the project into Eclipse as an existing Maven project.

3. Make sure Java 17 and Maven are configured.

4. Update `config.properties` if necessary.

5. Execute the tests using TestNG from Eclipse or Maven:

```bash
mvn test
```

## Project Goals

This project is part of my QA Automation learning path and portfolio.

Its main goal is to develop a maintainable UI automation framework while strengthening practical skills in Java, Selenium WebDriver, TestNG, and software testing principles.

## Future Improvements

- Expand Page Object coverage.
- Add more positive and negative test scenarios.
- Implement automated test reports.
- Add failure screenshots.
- Integrate the framework with GitHub Actions for CI/CD.
- Improve test data management.

---

**Author:** Michel Segura  
**Project:** Selenium Automation Framework