# Amazon E-Commerce Test Automation Framework

A BDD-based UI test automation framework for the Amazon India storefront, built with **Java 11**, **Selenium WebDriver 4**, and **Cucumber 7**, integrated with a **Jenkins declarative pipeline** for continuous test execution.

The framework covers end-to-end user journeys — product search, product detail validation, and cart interactions — with a clean separation between test logic, page interactions, and infrastructure concerns.

---

## Tech Stack

| Tool | Version | Purpose |
|---|---|---|
| Java | 11 | Core language |
| Selenium WebDriver | 4.18.1 | Browser automation |
| Cucumber | 7.15.0 | BDD / feature file execution |
| JUnit | 4.13.2 | Test runner |
| WebDriverManager | 5.7.0 | Automatic driver binary management |
| ExtentReports | 5.1.1 | HTML test reports |
| Log4j2 | 2.22.1 | Logging |
| Maven | 3.9+ | Build and dependency management |
| Jenkins | 2.x (LTS) | CI/CD pipeline |

---

## Project Structure

```
amazon-selenium-cucumber/
├── src/test/
│   ├── java/
│   │   ├── pages/                    # Page Object Model classes
│   │   │   ├── BasePage.java         # Shared driver helpers (click, type, scroll)
│   │   │   ├── HomePage.java
│   │   │   ├── SearchResultsPage.java
│   │   │   ├── ProductDetailPage.java
│   │   │   └── CartPage.java
│   │   ├── steps/                    # Cucumber step definitions
│   │   │   ├── HomePageSteps.java
│   │   │   ├── SearchResultsSteps.java
│   │   │   ├── ProductDetailSteps.java
│   │   │   ├── CartSteps.java
│   │   │   └── StepContext.java      # ThreadLocal page-object sharing
│   │   ├── hooks/
│   │   │   └── TestHooks.java        # Before/After hooks + failure screenshots
│   │   ├── runners/
│   │   │   ├── SmokeTestRunner.java
│   │   │   └── RegressionTestRunner.java
│   │   └── utils/
│   │       ├── DriverManager.java    # ThreadLocal WebDriver lifecycle
│   │       ├── ConfigReader.java     # Properties + system property override
│   │       ├── WaitUtils.java        # Explicit wait helpers
│   │       └── ScreenshotUtils.java  # Auto screenshot on failure
│   └── resources/
│       ├── features/
│       │   ├── search.feature
│       │   └── product.feature
│       └── config/
│           └── config.properties
├── reports/                          # Generated HTML/JSON/screenshots
├── Jenkinsfile                       # Declarative CI/CD pipeline
├── pom.xml
└── README.md
```

---

## Prerequisites

- Java 11 or higher (`java -version`)
- Maven 3.9+ (`mvn -version`)
- Google Chrome (latest) — driver managed automatically via WebDriverManager
- Jenkins 2.x with the following plugins installed:
  - Cucumber Reports Plugin
  - Pipeline plugin
  - Git plugin

---

## Running Tests Locally

**Run smoke tests (quick sanity check):**
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

**Run full regression suite:**
```bash
mvn test -Dcucumber.filter.tags="@regression"
```

**Run with a specific browser:**
```bash
mvn test -Dbrowser=firefox
```

**Run headless (CI/CD mode):**
```bash
mvn test -Dheadless=true -Dcucumber.filter.tags="@smoke"
```

---

## CI/CD — Jenkins Pipeline

The `Jenkinsfile` at the project root defines a **declarative pipeline** with four stages.

### Pipeline Stages

```
Checkout  →  Validate & Compile  →  Run Tests  →  Publish Reports
```

| Stage | Description |
|---|---|
| Checkout | Pulls source from SCM (Git) |
| Validate & Compile | Compiles test sources; catches broken code before test execution |
| Run Tests | Executes Cucumber scenarios via Maven; passes all params as `-D` system properties |
| Publish Reports | Publishes Cucumber HTML report; archives screenshots and JSON output |

### Pipeline Parameters

The pipeline is parameterised — no `Jenkinsfile` edits needed to change behaviour:

| Parameter | Options | Default | Purpose |
|---|---|---|---|
| `BROWSER` | chrome, firefox | chrome | Target browser |
| `TAG` | @smoke, @regression, @search, @product | @smoke | Cucumber tag filter |
| `HEADLESS` | true / false | true | Headless mode (always true in CI) |

### Pipeline Policies

- **`disableConcurrentBuilds()`** — prevents two triggers from running simultaneously and conflicting on shared resources
- **`timeout(30, MINUTES)`** — build is aborted if a test hangs, avoiding executor starvation
- **`buildDiscarder(10 builds)`** — limits disk usage by retaining only the last 10 build artefacts
- **`cleanWs()`** in `post.always` — workspace is wiped after every run for a clean slate

### Setting Up Jenkins

1. Create a new **Pipeline** job in Jenkins
2. Under *Pipeline definition*, select **Pipeline script from SCM**
3. Set SCM to **Git** and enter your repository URL
4. Set *Script Path* to `Jenkinsfile`
5. Save and click **Build with Parameters**

Jenkins will automatically pick up the `Jenkinsfile` from the repo root on every triggered build.

---

## Design Decisions

**Page Object Model** — Each page has its own class; locators and interaction methods are kept entirely separate from test assertions. `BasePage` provides shared helpers (`click`, `type`, `scrollIntoView`) so individual page classes stay focused and DRY.

**ThreadLocal WebDriver** — `DriverManager` stores the driver in a `ThreadLocal`, making the framework safe for parallel test execution without any shared-state conflicts between threads.

**Config externalisation** — All environment values (URL, browser, timeouts) live in `config.properties` and are overridable at runtime via `-D` system properties. The Jenkins pipeline passes these as Maven arguments, so switching environments or browsers requires no code change.

**StepContext** — Cucumber re-instantiates step definition classes per scenario, so page objects cannot be shared via constructors. `StepContext` uses `ThreadLocal` fields to pass page objects between step classes cleanly, without introducing a singleton or static mutable state.

**Explicit waits over Thread.sleep** — `WaitUtils` wraps `WebDriverWait` with named methods. Implicit waits are kept to a minimum to avoid masking real synchronisation issues.

**Failure screenshots** — The `@After` hook in `TestHooks` captures a timestamped screenshot whenever a scenario fails. Screenshots are stored under `reports/screenshots/` and archived by Jenkins as build artefacts, making failures easy to investigate without re-running.

---

## Reports

After each run, reports are generated in the `reports/` directory and published to Jenkins:

| Report | Location | Published by |
|---|---|---|
| Smoke HTML | `reports/smoke-report.html` | Jenkins Cucumber plugin |
| Regression HTML | `reports/regression-report.html` | Jenkins Cucumber plugin |
| JSON (for CI parsing) | `reports/*.json` | Archived as build artefact |
| Failure screenshots | `reports/screenshots/` | Archived as build artefact |

---

## Potential Improvements

- Enable parallel scenario execution using JUnit Platform + Cucumber parallel plugin
- Add RestAssured API-layer tests for cart and order endpoints
- Introduce a JSON-based test data layer via Jackson for data-driven scenarios
- Add a GitHub Actions workflow as an alternative to Jenkins for open-source use
- Integrate Slack notifications on build failure via Jenkins Slack plugin
