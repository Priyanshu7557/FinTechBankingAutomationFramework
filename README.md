# FinTech Banking Automation Framework

A hybrid UI and REST API automation framework built using Java, Selenium WebDriver, TestNG, REST Assured, Maven, and Jenkins.

This project demonstrates automation testing concepts through a public banking demo application and a sample REST API.

## Project Overview

The main objective of this framework is to automate selected UI and API test scenarios, validate application behavior, and demonstrate a maintainable automation framework structure.

**Applications under test:**
- UI: ParaBank Demo
- API: JSONPlaceholder

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 26 | Programming language |
| Selenium WebDriver 4.35.0 | UI automation |
| TestNG 7.11.0 | Test execution and test management |
| REST Assured 5.5.0 | REST API automation |
| Maven | Build and dependency management |
| Jenkins | CI/CD pipeline example |
| Git & GitHub | Version control |

## Framework Features

- Hybrid UI and API automation
- Page Object Model (POM)
- Reusable WebDriver setup
- Chrome and Firefox browser support
- Explicit waits
- TestNG annotations and test suite execution
- Failure screenshot capture through TestNG listener
- REST API response validation
- Maven-based test execution
- Jenkins pipeline example

## Test Coverage

### UI Testing – ParaBank

- Verify the ParaBank homepage login panel.
- Verify error feedback for invalid login credentials.

### API Testing – JSONPlaceholder

- GET: Retrieve a post and validate the response.
- POST: Submit a sample post and validate returned values.
- PUT: Update a sample post and validate returned values.
- DELETE: Send a delete request and validate the response status.

## Project Structure

```text
FinTechBankingAutomationFramework/
│
├── src/
│   └── test/
│       ├── java/
│       │   └── com/priyanshu/qa/
│       │       ├── api/
│       │       ├── config/
│       │       ├── driver/
│       │       ├── listeners/
│       │       ├── pages/
│       │       └── tests/
│       │
│       └── resources/
│           └── config.properties
│
├── screenshots/
├── Jenkinsfile
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md
```

## Prerequisites

- JDK 26
- Maven 3.9 or later
- IntelliJ IDEA (recommended)
- Firefox or Chrome browser
- Internet connection

## How to Run the Project

Clone the repository:

```bash
git clone https://github.com/Priyanshu7557/FinTechBankingAutomationFramework.git
```

Navigate to the project directory:

```bash
cd FinTechBankingAutomationFramework
```

Run the complete test suite:

```bash
mvn clean test
```

Run API tests only:

```bash
mvn clean test -Dtest=PostApiTests
```

Run UI tests only:

```bash
mvn clean test -Dtest=ParaBankUiTests
```

Run tests using Firefox:

```bash
mvn clean test -Dbrowser=firefox
```

Run tests in headless mode:

```bash
mvn clean test -Dheadless=true
```

## Test Reports

After execution, TestNG and Maven Surefire reports are generated inside:

```text
target/surefire-reports/
```

Important report files include:

- `index.html`
- `emailable-report.html`
- `testng-results.xml`
- `TestSuite.txt`

Failure screenshots are captured by the TestNG listener when a UI test fails.

## Test Execution Result

The recorded execution shown in the project's TestNG report:

- Total tests: 6
- Passed: 6
- Failed: 0
- Skipped: 0

## Project Screenshots

### 1. Project Structure

![Project Structure](screenshots/project-structure.png)

### 2. ParaBank Homepage

![ParaBank Homepage](screenshots/parabank-homepage.png)

### 3. Test Execution

![Test Execution](screenshots/test-execution.png)

### 4. TestNG Execution Report

![TestNG Report](screenshots/testng-report.png)

## CI/CD

A `Jenkinsfile` is included as an example pipeline configuration for running the Maven automation suite through Jenkins.

## Important Notes

- This is a learning and portfolio demonstration project.
- ParaBank is a public demo application, not a real banking environment.
- JSONPlaceholder simulates API write operations; changes are not permanently stored.
- No real banking transactions, payments, or financial data are involved.
- Never use real banking credentials or personal financial information.

## Author

**Priyanshu Rai**

GitHub: [Priyanshu7557](https://github.com/Priyanshu7557)

Project Repository: [FinTechBankingAutomationFramework](https://github.com/Priyanshu7557/FinTechBankingAutomationFramework)
