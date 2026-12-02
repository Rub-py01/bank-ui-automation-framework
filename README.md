# Bank UI Automation Framework

[![UI tests](https://github.com/Rub-py01/bank-ui-automation-framework/actions/workflows/ci.yml/badge.svg)](https://github.com/Rub-py01/bank-ui-automation-framework/actions/workflows/ci.yml)
![Java 17](https://img.shields.io/badge/Java-17-blue)
![Selenium 4](https://img.shields.io/badge/Selenium-4-43B02A)
![Cucumber 7](https://img.shields.io/badge/Cucumber-BDD-23D96C)
![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)

End-to-end UI test automation for an online banking application, built with **Java, Selenium WebDriver, Cucumber (BDD)** and the **Page Object Model**. Reports are produced with **Allure** and the built-in Cucumber HTML report, and a **GitHub Actions** pipeline runs the suite headless on every push and pull request.

![Test report overview](docs/images/report.png)

![Scenario details](docs/images/report-details.png)

The system under test is [ParaBank](https://parabank.parasoft.com/parabank), a public demo bank published by Parasoft for testing practice. All data used here is fictional, and every scenario creates its own customer, so scenarios are independent and can run in any order.

> This is a personal portfolio project. It does not contain code, data or naming from any employer or client.

## What is covered

| Feature | Scenarios | Business rules checked |
|---|---|---|
| Registration | valid registration, duplicate username, password mismatch | account is created and the user is logged in; validation messages |
| Login / logout | valid login, invalid credentials (outline), logout | only valid customers see accounts; session ends on logout |
| Accounts | open savings and checking accounts (outline) | new account id is returned and listed in the overview |
| Transfers | transfer between own accounts, multiple amounts (outline) | confirmation message and **balance of both accounts changes by the exact amount** |

Scenarios are tagged `@smoke`, `@regression` and `@negative` so that fast feedback and the full suite can be run separately.

## Tech stack

| Area | Choice |
|---|---|
| Language | Java 17 |
| Browser automation | Selenium WebDriver 4 (drivers managed by Selenium Manager) |
| BDD | Cucumber 7 + PicoContainer (dependency injection) |
| Test runner | JUnit 5 Platform Suite via Maven Surefire |
| Assertions | AssertJ |
| Reporting | Allure + Cucumber HTML report, screenshot attached on failure |
| CI | GitHub Actions |

## Architecture

```mermaid
flowchart LR
    F[Feature files<br/>Gherkin] --> S[Step definitions]
    S --> P[Page objects]
    P --> B[BasePage<br/>explicit waits]
    B --> D[WebDriver]
    S --> C[TestContext<br/>per-scenario state]
    H[Hooks<br/>screenshot + quit] --> C
    D --> DF[DriverFactory<br/>chrome / firefox / edge]
    DF --> CFG[TestConfig<br/>-D options, config.properties]
```

Design decisions:

- **Page Object Model.** All locators and UI interactions live in `pages/`. Step definitions only describe behavior and assertions.
- **Explicit waits only.** `BasePage` wraps Selenium calls with `WebDriverWait`; there are no `Thread.sleep` calls. Drop-downs that are filled asynchronously are awaited explicitly.
- **Isolated scenarios.** `TestContext` is created per scenario by PicoContainer. There is no static or shared state, which also makes parallel execution a realistic next step.
- **Unique test data.** `TestDataFactory` generates a new fictional customer per scenario because the demo bank is shared.
- **Configuration from the outside.** Browser, headless mode and base URL are plain `-D` options with sensible defaults.

## Project structure

```
.
├── .github/
│   ├── workflows/ci.yml            # CI pipeline
│   ├── ISSUE_TEMPLATE/bug_report.md
│   └── pull_request_template.md
├── docs/images/                    # report screenshots used in this README
├── src/test/
│   ├── java/com/rubensfaria/bankqa/
│   │   ├── config/                 # TestConfig
│   │   ├── context/                # TestContext (per-scenario state)
│   │   ├── driver/                 # DriverFactory
│   │   ├── pages/                  # Page objects
│   │   ├── runner/                 # RunCucumberTest
│   │   ├── steps/                  # Step definitions and Hooks
│   │   └── utils/                  # Customer, TestDataFactory, Money
│   └── resources/
│       ├── features/               # Gherkin scenarios
│       ├── config.properties
│       ├── junit-platform.properties
│       └── allure.properties
├── pom.xml
├── LICENSE
└── README.md
```

## Getting started

**Prerequisites:** JDK 17+, Maven 3.9+ and Google Chrome (or Firefox / Edge).

```bash
git clone https://github.com/Rub-py01/bank-ui-automation-framework.git
cd bank-ui-automation-framework

# smoke tests, visible browser
mvn test -Dcucumber.filter.tags="@smoke"

# full suite, headless
mvn test -Dheadless=true -Dcucumber.filter.tags="@smoke or @regression"

# other browser, other environment
mvn test -Dbrowser=firefox -Dbase.url=https://parabank.parasoft.com/parabank
```

| Option | Default | Description |
|---|---|---|
| `browser` | `chrome` | `chrome`, `firefox` or `edge` |
| `headless` | `false` | run without a visible browser window |
| `base.url` | ParaBank public URL | application under test |
| `cucumber.filter.tags` | none | Cucumber tag expression, e.g. `@smoke and not @negative` |

## Reports

- **Cucumber HTML:** `target/cucumber-reports/report.html` (opens in any browser, includes failure screenshots).
- **Allure:** results are written to `target/allure-results`. With the [Allure CLI](https://allurereport.org/docs/install/) installed:

  ```bash
  allure serve target/allure-results
  ```

In CI, both folders are uploaded as the `test-reports` artifact of each workflow run.

## Continuous integration

`.github/workflows/ci.yml` runs on push and pull request to `main` (smoke tag), every Monday (smoke + regression), and on demand with a custom tag expression. It uses Java 17, caches Maven dependencies and always uploads the reports, even when tests fail.

## Known limitations

- ParaBank is a shared public demo. It can be slow or temporarily unavailable, which can fail a run for reasons unrelated to the framework. Re-run before investigating.
- The suite currently runs sequentially to be polite to the shared demo environment.

## Roadmap

- [ ] Publish the Allure report to GitHub Pages from CI
- [ ] Add bill payment and funds-transfer negative scenarios
- [ ] Cross-browser matrix in CI
- [ ] Parallel execution with a per-thread driver

## Author

**Rubens Faria**: Senior QA Automation Engineer · [LinkedIn](https://www.linkedin.com/in/rubens-faria) · [GitHub](https://github.com/Rub-py01)

## License

Released under the [MIT License](LICENSE).
