# Learn Playwright with Java (Page Object Model)

A small Playwright project for learning. Tests run against the public TodoMVC demo app at https://demo.playwright.dev/todomvc/.

## Structure

```
src/test/java/pages/TodoPage.java   Page Object: locators + actions
src/test/java/tests/BaseTest.java   Starts/stops Playwright, browser, page per test
src/test/java/tests/TodoTest.java   Tests that use the page object
pom.xml                             Playwright + JUnit 5 dependencies
```

## Setup

- JDK 21 with `JAVA_HOME` set to the JDK folder
- Maven 3.9+

The first run downloads the Playwright browser automatically.

## Run

```powershell
mvn test
```
