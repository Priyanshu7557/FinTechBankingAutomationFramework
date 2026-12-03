# FinTech Banking Automation Framework

A portfolio-oriented hybrid automation project demonstrating UI and REST API testing with Java.

**Scope and honesty:** This is a learning framework using the public ParaBank demo UI and JSONPlaceholder test API. It is not connected to a real bank, does not perform real financial transactions, and is not production-grade. JSONPlaceholder simulates write operations and does not persist changes. Never use real banking credentials or personal/payment data.

## Included test coverage
### UI — ParaBank demo
- Verify home page login panel.
- Submit invalid credentials and verify error feedback.
- Selenium WebDriver with Chrome/Firefox selection.
- Page Object Model, explicit waits, TestNG lifecycle.
- Failure screenshot capture.

### API — JSONPlaceholder
- GET a post and validate status and JSON fields.
- POST a sample post and validate returned values.
- PUT an existing sample post and validate returned values.
- DELETE a sample post and validate status.

## Stack
Java 26, Selenium 4.35.0, TestNG 7.11.0, REST Assured 5.5.0, Maven, Surefire.

## Requirements
JDK 26, Maven 3.9+, Chrome or Firefox, internet access.

## Run
All tests: `mvn clean test`
API only: `mvn clean test -Dtest=PostApiTests`
UI only: `mvn clean test -Dtest=ParaBankUiTests`
Firefox: `mvn clean test -Dbrowser=firefox`
Headless: `mvn clean test -Dheadless=true`

## Reports
Surefire/TestNG reports: `target/surefire-reports/`
Failure screenshots: `screenshots/` (created only when a UI test fails).

## Project structure
`src/test/java/com/priyanshu/qa/` contains config, driver, page objects, listener, UI tests and API tests. `src/test/resources/config.properties` stores environment settings.

## Before publishing
Run the suite yourself, verify the actual result, add genuine screenshots from your run, and update this README with your observed results. Do not claim tests passed unless you have run them.

For learning and portfolio demonstration only.
