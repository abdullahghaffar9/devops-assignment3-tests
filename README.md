# DevOps Assignment 3 - Selenium Tests

This repository contains JUnit 5 browser tests that verify a deployed web application using Selenium WebDriver and Google Chrome.

The tests cover basic application availability, page structure, image, link, URL, performance, and responsive viewport checks.

## Technology

- Java
- Maven
- JUnit 5
- Selenium WebDriver
- Headless Chrome

## Test Target

The test suite is configured to connect to the deployed application URL defined in `TestTechsol.BASE_URL`.

For repeatable local use, update this constant if the deployment URL changes.

## Run the Tests

Make sure Java, Maven, Chrome, and ChromeDriver are installed and that ChromeDriver is available on `PATH`.

```bash
mvn test
```

## Structure

```text
pom.xml
src/test/java/TestTechsol.java
```

The test class creates a Chrome session before each test and closes it after execution.
