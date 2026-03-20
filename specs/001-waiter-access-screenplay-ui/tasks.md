# Tasks: Waiter Access and Protected Navigation Validation

**Input**: Design documents from `/specs/001-waiter-access-screenplay-ui/`
**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Tests**: In this repository, automation scenarios are the product. Define the required Gherkin, Screenplay, and verification tasks for every user story.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2)
- Include exact file paths in descriptions

## Path Conventions

- **Automation project**: `src/test/java/` and `src/test/resources/` at repository root
- Java packages use `co/com/sofka/workshop/waiter/` for actors, tasks, interactions, questions, step definitions, hooks, and UI targets
- Feature files live under `src/test/resources/features/`
- Test data and runtime config live under `src/test/resources/test-data/`, `serenity.conf`, and `README.md`

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Initialize the Gradle + Serenity + Cucumber automation project and establish the Screenplay skeleton.

- [X] T001 Create the Java 17 Gradle automation manifest in `build.gradle` and `settings.gradle`
- [X] T002 Configure Serenity, Cucumber, reporting, and browser defaults in `serenity.conf` and `gradle.properties`
- [X] T003 Create the Screenplay package and resources structure under `src/test/java/co/com/sofka/workshop/waiter/` and `src/test/resources/`
- [X] T004 Create the initial Cucumber runner in `src/test/java/co/com/sofka/workshop/waiter/runners/WaiterAccessRunner.java`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Build the reusable automation foundation required before either user story can be implemented.

**⚠️ CRITICAL**: No user story work can begin until this phase is complete

- [X] T005 Create actor bootstrap and browser ability wiring in `src/test/java/co/com/sofka/workshop/waiter/actors/WorkshopActors.java` and `src/test/java/co/com/sofka/workshop/waiter/abilities/UseTheWeb.java`
- [X] T006 Create environment and credential readers in `src/test/java/co/com/sofka/workshop/waiter/utils/EnvironmentReader.java` and `src/test/java/co/com/sofka/workshop/waiter/models/EnvironmentProfile.java`
- [X] T007 Create seeded workshop fixtures in `src/test/resources/test-data/workshop-user.properties` and `src/test/resources/test-data/waiter-order-fixtures.json`
- [X] T008 [P] Create stable login and waiter UI targets in `src/test/java/co/com/sofka/workshop/waiter/userinterfaces/LoginPage.java`, `src/test/java/co/com/sofka/workshop/waiter/userinterfaces/NavigationBar.java`, and `src/test/java/co/com/sofka/workshop/waiter/userinterfaces/WaiterPage.java`
- [X] T009 [P] Create shared UI interactions in `src/test/java/co/com/sofka/workshop/waiter/interactions/ClickOn.java`, `src/test/java/co/com/sofka/workshop/waiter/interactions/EnterText.java`, `src/test/java/co/com/sofka/workshop/waiter/interactions/AcceptBrowserAlert.java`, and `src/test/java/co/com/sofka/workshop/waiter/interactions/WaitUntilVisible.java`
- [X] T010 [P] Create deterministic wait helpers in `src/test/java/co/com/sofka/workshop/waiter/utils/WaitStrategies.java`
- [X] T011 [P] Create shared verification questions in `src/test/java/co/com/sofka/workshop/waiter/questions/CurrentUrl.java`, `src/test/java/co/com/sofka/workshop/waiter/questions/LoginPageDisplayed.java`, `src/test/java/co/com/sofka/workshop/waiter/questions/TableStatus.java`, `src/test/java/co/com/sofka/workshop/waiter/questions/OrderSummaryItems.java`, `src/test/java/co/com/sofka/workshop/waiter/questions/OrderSummaryCleared.java`, and `src/test/java/co/com/sofka/workshop/waiter/questions/SuccessAlertText.java`
- [X] T012 Create fresh-session hooks and scenario isolation in `src/test/java/co/com/sofka/workshop/waiter/hooks/WorkshopHooks.java` and `serenity.conf`
- [X] T013 Create report narrative helpers in `src/test/java/co/com/sofka/workshop/waiter/utils/ReportNarratives.java`

**Checkpoint**: Foundation ready - both workshop stories can now be implemented independently

---

## Phase 3: User Story 1 - Submit a Waiter Order Through the Available Access Flow (Priority: P1) 🎯 MVP

**Goal**: Authenticate through the visible UI, reach the waiter module, build a seeded order, submit it successfully, and prove both the confirmation alert and the post-submit UI state.

**Independent Test**: Run the `@positive` scenario against the workshop environment and confirm the user logs in through the UI, reaches `/mesero`, selects table `A1`, adds `Gin Tonic Premium` and `Risotto de Trufa Negra`, submits the order, accepts the success alert, sees table `A1` become `Ocupada`, and sees the order summary return to its empty state.

### Tests for User Story 1 ⚠️

> **NOTE: Write the Gherkin FIRST, ensure it expresses the business journey, and capture the full positive waiter-order flow before Screenplay implementation**

- [X] T014 [US1] Create the positive waiter-order scenario in `src/test/resources/features/waiter_access_and_ordering.feature`
- [X] T015 [US1] Define the positive-flow expected business assertions and tags in `src/test/resources/features/waiter_access_and_ordering.feature`

### Implementation for User Story 1

- [X] T016 [P] [US1] Create the positive-flow data models in `src/test/java/co/com/sofka/workshop/waiter/models/WaiterUser.java`, `src/test/java/co/com/sofka/workshop/waiter/models/TableSelection.java`, `src/test/java/co/com/sofka/workshop/waiter/models/ProductSelection.java`, and `src/test/java/co/com/sofka/workshop/waiter/models/OrderExpectation.java`
- [X] T017 [P] [US1] Implement login and route-entry tasks in `src/test/java/co/com/sofka/workshop/waiter/tasks/OpenLoginPage.java` and `src/test/java/co/com/sofka/workshop/waiter/tasks/LoginWithWorkshopCredentials.java`
- [X] T018 [P] [US1] Implement waiter-order composition tasks in `src/test/java/co/com/sofka/workshop/waiter/tasks/SelectAvailableTable.java` and `src/test/java/co/com/sofka/workshop/waiter/tasks/AddProductsToOrder.java`
- [X] T019 [US1] Implement order submission behavior in `src/test/java/co/com/sofka/workshop/waiter/tasks/SubmitCurrentOrder.java`
- [X] T020 [US1] Map the positive Gherkin flow to Screenplay in `src/test/java/co/com/sofka/workshop/waiter/stepdefinitions/WaiterAccessStepDefinitions.java`
- [X] T021 [US1] Validate positive-flow reporting narratives and explicit assertions in `src/test/java/co/com/sofka/workshop/waiter/utils/ReportNarratives.java` and `src/test/java/co/com/sofka/workshop/waiter/stepdefinitions/WaiterAccessStepDefinitions.java`

**Checkpoint**: User Story 1 should be fully functional and independently testable as the workshop MVP

---

## Phase 4: User Story 2 - Redirect an Unauthenticated Visitor Away From Protected Content (Priority: P2)

**Goal**: Prove that a fresh unauthenticated visitor cannot open the waiter module directly and is redirected to the login experience instead.

**Independent Test**: Run the `@negative` scenario with a fresh browser session and confirm direct access to `/mesero` redirects to `/login`, shows `FoodTech Login`, and does not expose waiter-only content such as `Waiter Station` or table markers.

### Tests for User Story 2 ⚠️

- [X] T022 [US2] Create the protected-route rejection scenario in `src/test/resources/features/waiter_access_and_ordering.feature`
- [X] T023 [US2] Define the negative-flow redirect assertions and tags in `src/test/resources/features/waiter_access_and_ordering.feature`

### Implementation for User Story 2

- [X] T024 [P] [US2] Implement direct protected-route navigation in `src/test/java/co/com/sofka/workshop/waiter/tasks/OpenProtectedWaiterRoute.java`
- [X] T025 [P] [US2] Extend redirect and hidden-content assertions in `src/test/java/co/com/sofka/workshop/waiter/questions/CurrentUrl.java` and `src/test/java/co/com/sofka/workshop/waiter/questions/LoginPageDisplayed.java`
- [X] T026 [US2] Map the negative Gherkin flow to Screenplay in `src/test/java/co/com/sofka/workshop/waiter/stepdefinitions/WaiterAccessStepDefinitions.java`
- [X] T027 [US2] Validate unauthenticated-session handling and negative-flow reporting in `src/test/java/co/com/sofka/workshop/waiter/hooks/WorkshopHooks.java` and `src/test/java/co/com/sofka/workshop/waiter/utils/ReportNarratives.java`

**Checkpoint**: User Story 2 should work independently without relying on the positive-flow session or data

---

## Phase 5: Polish & Cross-Cutting Concerns

**Purpose**: Finish shared documentation, harden maintainability, and validate the complete workshop suite.

- [X] T028 [P] Review and normalize stable locator names across `src/test/java/co/com/sofka/workshop/waiter/userinterfaces/LoginPage.java`, `src/test/java/co/com/sofka/workshop/waiter/userinterfaces/NavigationBar.java`, and `src/test/java/co/com/sofka/workshop/waiter/userinterfaces/WaiterPage.java`
- [X] T029 [P] Document execution prerequisites and run commands in `README.md`
- [X] T030 Re-check environment profiles, credential resolution, and scenario tags in `serenity.conf`, `src/test/resources/test-data/workshop-user.properties`, and `src/test/resources/features/waiter_access_and_ordering.feature`
- [X] T031 Review shared Screenplay abstractions for duplication in `src/test/java/co/com/sofka/workshop/waiter/interactions/`, `src/test/java/co/com/sofka/workshop/waiter/questions/`, and `src/test/java/co/com/sofka/workshop/waiter/tasks/`
- [ ] T032 Run the workshop validation commands and inspect Serenity evidence in `target/site/serenity/`

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS all user stories
- **User Stories (Phase 3+)**: Both depend on Foundational phase completion
  - **US1** can start immediately after Foundational
  - **US2** can start immediately after Foundational and remains independently testable
- **Polish (Phase 5)**: Depends on the desired user stories being complete

### User Story Dependencies

- **User Story 1 (P1)**: Depends only on the shared foundation and defines the MVP
- **User Story 2 (P2)**: Depends only on the shared foundation and does not depend on US1 state

### Within Each User Story

- Business-readable Gherkin MUST be written before Screenplay implementation
- Targets, reusable interactions, and shared questions MUST exist before composite story tasks
- Tasks MUST be implemented before step definitions orchestrate them
- Explicit assertions and reporting narratives MUST be in place before story validation

### Parallel Opportunities

- `T008`, `T009`, `T010`, and `T011` can run in parallel after `T007`
- `T016`, `T017`, and `T018` can run in parallel after the feature file exists for US1
- `T024` and `T025` can run in parallel after the feature file exists for US2
- `T028` and `T029` can run in parallel during the polish phase

---

## Parallel Example: User Story 1

```bash
# After the US1 feature file exists:
Task: "Create positive-flow data models in src/test/java/co/com/sofka/workshop/waiter/models/"
Task: "Implement login tasks in src/test/java/co/com/sofka/workshop/waiter/tasks/OpenLoginPage.java and src/test/java/co/com/sofka/workshop/waiter/tasks/LoginWithWorkshopCredentials.java"
Task: "Implement order composition tasks in src/test/java/co/com/sofka/workshop/waiter/tasks/SelectAvailableTable.java and src/test/java/co/com/sofka/workshop/waiter/tasks/AddProductsToOrder.java"
```

## Parallel Example: User Story 2

```bash
# After the US2 feature file exists:
Task: "Implement direct-route navigation in src/test/java/co/com/sofka/workshop/waiter/tasks/OpenProtectedWaiterRoute.java"
Task: "Extend redirect questions in src/test/java/co/com/sofka/workshop/waiter/questions/CurrentUrl.java and src/test/java/co/com/sofka/workshop/waiter/questions/LoginPageDisplayed.java"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational
3. Complete Phase 3: User Story 1
4. **STOP and VALIDATE**: Run the `@positive` scenario independently
5. Review Serenity evidence before adding User Story 2

### Incremental Delivery

1. Complete Setup + Foundational → Foundation ready
2. Add User Story 1 → Validate successful waiter order flow
3. Add User Story 2 → Validate protected-route rejection independently
4. Finish polish tasks → Validate full suite and README instructions

### Parallel Team Strategy

With multiple developers:

1. Team completes Setup + Foundational together
2. After Foundation:
   - Developer A: User Story 1 tasks and assertions
   - Developer B: User Story 2 tasks and assertions
3. Team rejoins for README, cleanup, and full Serenity validation

---

## Notes

- All tasks follow the required checklist format with IDs, labels, and file paths
- The task list preserves two independent scenarios with one positive and one negative flow
- The positive scenario uses real login plus seeded workshop data and does not replace the existing login-only POM coverage
- The negative scenario validates direct access to `/mesero` with a fresh unauthenticated session
- Prefer stable selectors, explicit waits, and Screenplay questions over brittle locators or fixed sleeps
