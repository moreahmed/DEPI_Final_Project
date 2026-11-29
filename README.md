# SauceDemo UI Automation Testing

## Project Overview

This project focuses on automating UI test cases for the [SauceDemo](https://www.saucedemo.com/) web application using Selenium WebDriver, Java, and TestNG.

The project follows the **Page Object Model (POM)** design pattern to keep page locators, actions, and test cases organized and maintainable.

The automation project is part of the DEPI Final Project, developed collaboratively by a team of six members.

## Technologies & Tools

- **Programming Language:** Java
- **UI Automation:** Selenium WebDriver
- **Testing Framework:** TestNG
- **Build Management:** Maven
- **Design Pattern:** Page Object Model (POM)
- **Browser:** Mozilla Firefox
- **IDE:** IntelliJ IDEA
- **Version Control:** Git & GitHub

## Project Structure

```text
SauceDemo_Automation/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── Pages/
│   │           ├── LoginPage.java
│   │           └── CheckoutPage.java
│   │
│   └── test/
│       └── java/
│           ├── Base/
│           │   └── BaseTest.java
│           │
│           └── Testcases/
│               └── LoginTest.java
│
├── pom.xml
├── .gitignore
└── README.md
```

### Main Components

| Component | Description |
|---|---|
| `BaseTest.java` | Initializes the WebDriver, opens the application before each test, and closes the browser after execution. |
| `LoginPage.java` | Contains login page locators and reusable actions. |
| `LoginTest.java` | Contains authentication test cases and assertions. |
| `CheckoutPage.java` | Reserved for future checkout page implementation. |
| `pom.xml` | Manages project dependencies and Maven configuration. |

## Getting Started

### 1. Prerequisites

Before running the project, make sure you have installed:

- Java JDK
- Apache Maven
- Mozilla Firefox
- IntelliJ IDEA (recommended)

### 2. Clone the Repository

```bash
git clone https://github.com/moreahmed/DEPI_Final_Project.git
```

### 3. Navigate to the Automation Project

```bash
cd DEPI_Final_Project/SauceDemo_Automation
```

### 4. Install Dependencies

Maven will download the required dependencies defined in `pom.xml`.

```bash
mvn clean install
```

### 5. Run the Tests

To execute the automated test suite:

```bash
mvn clean test
```

You can also run the test class directly from IntelliJ IDEA using TestNG.

**Note:** The commands above assume Maven and the required TestNG/Selenium dependencies and test runner configuration are available in `pom.xml`.

## Implemented Test Module: Authentication (Login)

The Authentication module is implemented using the Page Object Model.

### Implemented Features

- Browser initialization and configuration.
- Navigation to the SauceDemo login page.
- Username and password input handling.
- Login button interaction.
- Error message retrieval and validation.
- URL validation after successful login.
- Test execution using TestNG assertions.

### Login Test Scenarios

| Test Case ID | Test Scenario | Expected Result |
|---|---|---|
| TC_SD_AUTH_002 | Login with valid credentials | User is redirected to the Products page. |
| TC_SD_AUTH_003 | Login with invalid username | Appropriate error message is displayed. |
| TC_SD_AUTH_004 | Login with invalid password | Appropriate error message is displayed. |
| TC_SD_AUTH_005 | Login with empty username | Username required error is displayed. |
| TC_SD_AUTH_006 | Login with empty password | Password required error is displayed. |
| TC_SD_AUTH_007 | Login with locked-out user | Locked-out user error is displayed. |
| TC_SD_AUTH_008 | Login with whitespace username | Invalid credentials error is displayed. |
| TC_SD_AUTH_009 | Login with whitespace password | Invalid credentials error is displayed. |

### Test Credentials

The following public SauceDemo test credentials are used:

| Field | Value |
|---|---|
| Username | `standard_user` |
| Password | `secret_sauce` |
| Locked-out Username | `locked_out_user` |

## Test Execution Results

The Authentication test suite was executed successfully.

| Metric | Result |
|---|---:|
| Total Test Cases | 8 |
| Passed | 8 |
| Failed | 0 |
| Skipped | 0 |
| Pass Rate | 100% |

## Current Project Status

| Module | Status |
|---|---|
| Authentication / Login | Completed |
| Checkout | Pending |
| Other UI Modules | Planned |

The Authentication module currently covers positive, negative, empty-field, locked-out-user, and whitespace input scenarios.

Additional modules will be added as the project progresses.

## Contributors

This project is developed collaboratively by a team of six members as part of the DEPI Final Project.

## Application Under Test

[SauceDemo - Demo E-commerce Application](https://www.saucedemo.com/)

---

*This project is intended for educational and software testing practice purposes.*
