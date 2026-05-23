# Milestone Master Tests

Java UI and API automation for Milestone Master.

## Stack

- Playwright Java for UI tests
- Rest Assured for API tests
- JUnit 5 for technical/API/smoke tests
- Cucumber JVM for business-readable UI journeys
- Allure for reports
- Maven and Java 25

## Environments

| Environment | Purpose | Frontend | API |
| --- | --- | --- | --- |
| `qa3` | Develop functional testing | `http://localhost:3001` | `http://localhost:8081/api/v1` |
| `qa` | Pre-prod regression testing | `http://localhost:3002` | `http://localhost:8082/api/v1` |
| `prod` | Production smoke testing only | `http://localhost:3003` | `http://localhost:8083/api/v1` |

Override defaults with environment variables or Maven system properties:

- `TEST_ENV` or `-Dtest.env`
- `APP_BASE_URL` or `-Dapp.base.url`
- `API_BASE_URL` or `-Dapi.base.url`
- `BROWSER` or `-Dbrowser`
- `HEADLESS` or `-Dheadless`
- `SMOKE_USER_EMAIL` or `-Dsmoke.user.email`
- `SMOKE_USER_PASSWORD` or `-Dsmoke.user.password`

`qa3` and `qa` default to the local seeded QA user:

```text
qa@milestonemaster.com / Simple123@
```

Production never has default credentials. Set `SMOKE_USER_EMAIL` and `SMOKE_USER_PASSWORD`.

## Run Tests

Install Playwright browsers once:

```powershell
mvn exec:java "-Dexec.classpathScope=test" "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.args=install chromium"
```

Run functional tests against `qa3`:

```powershell
mvn test -Pqa3-functional
```

Run regression tests against `qa`:

```powershell
mvn test -Pqa-regression
```

Run production smoke tests only:

```powershell
$env:SMOKE_USER_EMAIL="smoke@example.com"
$env:SMOKE_USER_PASSWORD="change-me"
mvn test -Pprod-smoke
```

Run a smaller slice:

```powershell
mvn test -Pqa3-functional -Dtest.groups="smoke" -Dcucumber.filter.tags="@smoke"
```

Run headed Chromium:

```powershell
mvn test -Pqa3-functional -Dheadless=false -Dbrowser=chromium
```

## Reporting

Allure results are written to:

```text
target/allure-results
```

Open the local report:

```powershell
mvn allure:serve
```

JUnit XML is written to:

```text
target/surefire-reports
```

Playwright screenshots and traces are saved only for failed Cucumber UI scenarios:

```text
target/playwright-screenshots
target/playwright-traces
```

## Tags

- `@functional`: develop/qa3 functional coverage
- `@regression`: qa pre-prod regression coverage
- `@smoke`: production-safe smoke checks
- `@ui`: browser scenarios
- `@api`: API checks
- `@auth`: authentication coverage

Production runs must use `prod-smoke`, which selects only `@smoke` tests.
