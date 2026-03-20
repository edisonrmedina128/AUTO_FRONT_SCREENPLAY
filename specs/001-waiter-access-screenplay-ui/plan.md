# Implementation Plan: Waiter Access and Protected Navigation Validation

**Branch**: `001-waiter-access-screenplay-ui` | **Date**: 2026-03-20 | **Spec**: `/home/edison-reinoso/Escritorio/sofka/semana6/AUTO_FRONT_SCREENPLAY/specs/001-waiter-access-screenplay-ui/spec.md`
**Input**: Feature specification from `/specs/001-waiter-access-screenplay-ui/spec.md`

## Summary

Build a Java 17 + Gradle + Serenity BDD + Cucumber + Selenium WebDriver
Screenplay automation project that validates the existing `../FoodTech-Front2`
frontend through two independent UI scenarios: a positive waiter ordering flow
using the real login path and real backend on a seeded workshop environment, and
one negative protected-route redirect flow that verifies unauthenticated access
is sent back to login. The solution will use environment-based configuration,
stable selectors, deterministic waits, Serenity-managed WebDriver, and
reporting-focused Screenplay abstractions.

## Technical Context

**Language/Version**: Java 17  
**Primary Dependencies**: Gradle, Serenity BDD, Serenity Screenplay, Serenity Cucumber, Selenium WebDriver, JUnit-compatible Serenity runner  
**Storage**: N/A; configuration and fixture files only under `src/test/resources/`  
**Testing**: Cucumber feature execution with Serenity reports and Screenplay assertions  
**Target Platform**: Linux development environment executing Chrome through Serenity WebDriver against the web frontend at `../FoodTech-Front2`  
**Project Type**: Web UI automation test suite for a protected frontend  
**Performance Goals**: Two scenarios execute reliably in a workshop run, each
scenario completes in under 2 minutes, and the full suite completes in under 10
minutes including report generation  
**Constraints**: Real login form and real backend must be used for the positive
flow; the workshop environment must be seeded/resettable; selectors must prefer
`data-testid`, stable IDs, and durable visible outcomes; no arbitrary sleeps;
browser session must restart for each scenario; coverage must remain different
from the login-only POM suite  
**Scale/Scope**: One automation project, two new independent scenarios, one
positive waiter-order flow and one negative protected-route redirect flow,
focused on the waiter module and protected navigation only

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

- **PASS (pre-design)** Gherkin will stay business-readable: the feature file
  will describe user intent, table selection, order submission, and redirect
  outcomes without exposing locator or wait mechanics.
- **PASS (pre-design)** The feature remains exactly two independent UI
  scenarios with one positive flow and one negative flow.
- **PASS (pre-design)** The planned Screenplay coverage focuses on protected
  navigation and waiter ordering, not login-only validation already covered in
  the POM repository.
- **PASS (pre-design)** The design will document stable selectors, seeded test
  data, and deterministic waits tied to observable UI state.
- **PASS (pre-design)** Base URL, credentials, browser, and timeouts will be
  externalized through Serenity/Gradle/environment configuration.
- **PASS (pre-design)** The structure will separate actors, tasks,
  interactions, questions, hooks, UI targets, and explicit assertions with
  Serenity-readable reports.
- **PASS (post-design)** `research.md`, `data-model.md`, `contracts/`, and
  `quickstart.md` define a Screenplay architecture with stable selectors,
  seeded environment assumptions, deterministic waits, and clear Serenity
  evidence expectations.

## Project Structure

### Documentation (this feature)

```text
specs/001-waiter-access-screenplay-ui/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   └── ui-observables.yaml
└── tasks.md
```

### Source Code (repository root)

```text
build.gradle
settings.gradle
serenity.conf
src/
└── test/
    ├── java/
    │   └── co/com/sofka/workshop/waiter/
    │       ├── actors/
    │       │   └── WorkshopActors.java
    │       ├── abilities/
    │       │   └── UseTheWeb.java
    │       ├── hooks/
    │       │   └── WorkshopHooks.java
    │       ├── interactions/
    │       │   ├── ClickOn.java
    │       │   ├── EnterText.java
    │       │   ├── AcceptBrowserAlert.java
    │       │   └── WaitUntilVisible.java
    │       ├── models/
    │       │   ├── EnvironmentProfile.java
    │       │   ├── WaiterUser.java
    │       │   ├── TableSelection.java
    │       │   ├── ProductSelection.java
    │       │   └── OrderExpectation.java
    │       ├── questions/
    │       │   ├── CurrentUrl.java
    │       │   ├── LoginPageDisplayed.java
    │       │   ├── TableStatus.java
    │       │   ├── OrderSummaryItems.java
    │       │   ├── OrderSummaryCleared.java
    │       │   └── SuccessAlertText.java
    │       ├── runners/
    │       │   └── WaiterAccessRunner.java
    │       ├── stepdefinitions/
    │       │   └── WaiterAccessStepDefinitions.java
    │       ├── tasks/
    │       │   ├── OpenLoginPage.java
    │       │   ├── LoginWithWorkshopCredentials.java
    │       │   ├── OpenProtectedWaiterRoute.java
    │       │   ├── SelectAvailableTable.java
    │       │   ├── AddProductsToOrder.java
    │       │   └── SubmitCurrentOrder.java
    │       ├── userinterfaces/
    │       │   ├── LoginPage.java
    │       │   ├── NavigationBar.java
    │       │   └── WaiterPage.java
    │       └── utils/
    │           ├── EnvironmentReader.java
    │           ├── WaitStrategies.java
    │           ├── TestDataLoader.java
    │           └── ReportNarratives.java
    └── resources/
        ├── features/
        │   └── waiter_access_and_ordering.feature
        ├── test-data/
        │   ├── workshop-user.properties
        │   └── waiter-order-fixtures.json
        └── serenity.conf
```

**Structure Decision**: Use a single Gradle automation project rooted at the
repository, organized by Screenplay responsibility. Feature files live under
`src/test/resources/features/`; test data and environment-backed fixtures live
under `src/test/resources/test-data/`; Java classes are grouped by actors,
abilities, hooks, interactions, models, questions, runners, step definitions,
tasks, user interfaces, and utilities so the two scenarios stay readable,
reusable, and independently executable.

## Complexity Tracking

No constitutional violations or additional complexity waivers are required for
this feature. The plan uses the repository-standard automation stack and keeps
scope limited to two workshop scenarios.
