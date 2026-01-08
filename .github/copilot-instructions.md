# Copilot Instructions for ME_QA_XGOOGLE_FORM

## Project Overview
A Selenium-based QA automation project for testing Google Forms. Built with Java/Gradle, using TestNG for test orchestration. The project follows a structured pattern with wrapper methods and automated test validation with quality metrics.

## Architecture & Key Components

### Test Structure (`src/test/java/demo/`)
- **TestCases.java**: Main test class extending ChromeDriver setup. Tests follow `testCase01`, `testCase02` naming convention. Pre-configured with logging and window maximization.
- **Wrappers.java**: Utility class for reusable Selenium wrappers (wait conditions, element interactions, alerts). Imports `WebDriverWait`, `Duration`, and common Selenium classes.
- **testng.xml**: Single test suite "Test Suite for Buildout" with class reference to TestCases.

### Build Configuration (build.gradle)
- **Dependencies**: Selenium 4.21.0 (main), TestNG 6.9.10 (test only)
- **Test Runner**: TestNG with default listeners (generates HTML reports in `build/reports/tests/test/`)
- **Logging**: Chrome driver logs → `build/chromedriver.log`; browser/driver logs enabled via LoggingPreferences
- **Quality Checks**: Checkstyle plugin (configured in `__CRIO__/checkstyle.xml`) runs on test code only

## Development Workflows

### Running Tests
```bash
# Gradle wrapper (preferred)
./gradlew test                  # Run all tests in TestCases
./gradlew clean test            # Clean build before testing

# Windows batch files
run_platform_assesment.bat      # Assessment-specific runner
```

### Assessment Criteria
Validation rules are defined in `assesment/INSTRUCTIONS.json`:
- **WebDriverWait**: Minimum 1 instance required (no hardcoded Thread.sleep beyond 20)
- **Comments**: Minimum 3 documentation comments expected
- **Logging**: Minimum 3 System.out.println statements required
- **Chrome Logs**: Tests validate specific commands/navigation (e.g., "Navigate", "forms" in logs)

## Key Patterns & Conventions

### Test Method Pattern
```java
@Test
public void testCase01() {
    // 1. Navigation/Setup
    // 2. Element interaction via Wrappers
    // 3. Assertions/Validations
}
```

### WebDriverWait Usage (Required)
Use `WebDriverWait` with `ExpectedConditions` for all element waits—not Thread.sleep:
```java
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.presenceOf(element));
```

### Wrapper Method Structure
Place reusable Selenium operations in [Wrappers.java](src/test/java/demo/wrappers/Wrappers.java):
- Element finding with explicit waits
- Alert handling (import `org.openqa.selenium.Alert`)
- Form filling patterns
- Navigation helpers

### ChromeDriver Setup
Configured in `@BeforeTest`:
- Logging prefs enabled for BROWSER and DRIVER logs
- `--remote-allow-origins=*` flag for CORS bypass
- Window maximized automatically
- Selenium Manager handles driver lifecycle (no manual WebDriverManager needed)

## Integration Points

- **ChromeDriver Logs**: Monitored for test validation (check `build/chromedriver.log`)
- **TestNG XML Configuration**: Points to [testng.xml](src/test/resources/testng.xml)—modify to add/exclude test classes
- **Output**: HTML reports auto-generated in `build/reports/tests/test/index.html`

## Quick Reference

| Task | File |
|------|------|
| Add test methods | [TestCases.java](src/test/java/demo/TestCases.java#L13) |
| Add Selenium helpers | [Wrappers.java](src/test/java/demo/wrappers/Wrappers.java#L10) |
| Configure test suite | [testng.xml](src/test/resources/testng.xml) |
| Update dependencies | [build.gradle](build.gradle#L18) |
| Code quality rules | [checkstyle.xml](__CRIO__/checkstyle.xml) |

## Notes for AI Agents
- Selenium Manager auto-manages ChromeDriver; no manual driver setup needed
- Use `package demo` and `package demo.wrappers` structure—match existing packages
- All test assertions and logging statements visible in test report HTML
- Assessment validates command sequences in Chrome logs, not just functional outcomes
