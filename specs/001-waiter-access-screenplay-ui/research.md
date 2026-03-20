# Research: Waiter Access and Protected Navigation Validation

## Decision 1: Model the project as a single Serenity Screenplay automation suite

- **Decision**: Use one Java 17 + Gradle automation project with Screenplay
  packages for actors, tasks, interactions, questions, hooks, utilities, and UI
  targets.
- **Rationale**: The repository scope is small, the workshop requires only two
  scenarios, and Screenplay responsibilities map directly to the feature's
  business actions and assertions.
- **Alternatives considered**:
  - Separate modules for core automation and features: rejected because the
    workshop scope does not justify the extra build complexity.
  - Page Object-only organization: rejected because the constitution mandates an
    actor-centered Screenplay design.

## Decision 2: Configure environments through Serenity and runtime properties

- **Decision**: Keep the frontend base URL, environment name, browser choice,
  timeout values, and workshop credentials externalized through `serenity.conf`,
  Gradle system properties, and environment variables.
- **Rationale**: This supports local, workshop, and CI execution without code
  changes and keeps sensitive values out of the codebase.
- **Alternatives considered**:
  - Hard-coded URLs and credentials in tasks: rejected because it violates the
    constitution and would make the suite brittle.
  - Multiple duplicated config files per environment with no overrides:
    rejected because Gradle and Serenity already provide layered configuration.

## Decision 3: Use Serenity-managed WebDriver with scenario-level browser restart

- **Decision**: Let Serenity manage Chrome WebDriver and restart the browser for
  each scenario.
- **Rationale**: The negative redirect flow must start unauthenticated, while
  the positive flow must log in with a clean session. Scenario-level browser
  restart guarantees isolation without custom cleanup logic.
- **Alternatives considered**:
  - Shared browser session with manual local-storage cleanup: rejected because
    it introduces avoidable test coupling.
  - Manual WebDriver lifecycle management: rejected because Serenity already
    covers this reliably and reports it better.

## Decision 4: Prefer stable selectors exposed by the SUT and narrow login hooks

- **Decision**: Use `data-testid` and related stable attributes for waiter-page
  elements, use input IDs for login fields, and use route plus visible login
  content for redirect assertions.
- **Rationale**: `../FoodTech-Front2` already exposes `data-testid` for table,
  product, and order-summary elements, while the login form exposes stable `id`
  attributes. This produces durable selectors without brittle XPath.
- **Alternatives considered**:
  - Text-heavy XPath selectors: rejected because wording or layout changes could
    break the suite unnecessarily.
  - CSS chains tied to visual structure: rejected because they are brittle and
    harder to read in Screenplay targets.

## Decision 5: Use deterministic waits tied to observable state transitions

- **Decision**: Implement reusable waits around route availability, element
  visibility, clickability, browser alerts, table status changes, and order
  summary clearing. Do not use arbitrary sleeps.
- **Rationale**: The waiter flow mixes page rendering, backend submission,
  kitchen-task refresh, and browser alerts. Observable waits are the only stable
  way to keep the suite deterministic.
- **Alternatives considered**:
  - Fixed sleeps before each assertion: rejected because they slow the suite and
    remain flaky under variable backend timing.
  - Implicit waits only: rejected because they do not model alert handling or
    business-state transitions clearly enough.

## Decision 6: Keep the positive scenario on the real login path and real backend, but require seeded workshop data

- **Decision**: The positive scenario will use the real login form, valid
  workshop credentials, and a reachable backend that exposes seeded/resettable
  waiter data.
- **Rationale**: This respects the approved clarifications, keeps the flow
  distinct from login-only coverage, and still enables deterministic assertions
  on known tables and products.
- **Alternatives considered**:
  - Demo-mode entry: rejected because the clarification explicitly approved real
    login plus real backend.
  - Session preloading: rejected because it hides the visible business entry
    point.
  - Shared non-resettable data: rejected because it increases workshop flakiness.

## Decision 7: Use dual success evidence for order submission

- **Decision**: Treat successful order submission as the combination of the
  success alert text plus in-page state changes: occupied table status and a
  cleared active order summary.
- **Rationale**: Any single signal could be partial. Dual evidence confirms both
  server acknowledgement and UI state propagation.
- **Alternatives considered**:
  - Alert-only validation: rejected because it would miss stale UI state.
  - UI-state-only validation: rejected because it would ignore the explicit
    confirmation required by the approved spec.

## Decision 8: Target `/mesero` directly for the negative protected-route scenario

- **Decision**: Exercise direct unauthenticated access against the waiter route.
- **Rationale**: The waiter route is the business module under automation and is
  protected by the same route guard as the rest of the application. Using it
  keeps the negative scenario aligned with the workshop scope.
- **Alternatives considered**:
  - Root redirect validation: rejected because it is less explicit.
  - A different protected route such as bar or kitchen: rejected because it adds
    scope without improving confidence in the workshop flow.

## Decision 9: Optimize Serenity reporting around business tasks and questions

- **Decision**: Give actors, tasks, and questions business-readable names and
  keep assertions in Screenplay questions so Serenity reports explain both the
  action and the validated outcome.
- **Rationale**: The workshop requires reports that can be read without diving
  into implementation details.
- **Alternatives considered**:
  - Assertion-heavy step definitions: rejected because they flatten report value.
  - Generic task naming: rejected because it obscures the business story in the
    report output.
