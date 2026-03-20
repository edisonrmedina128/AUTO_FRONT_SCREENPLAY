<!--
Sync Impact Report
- Version change: template -> 1.0.0
- Modified principles:
  - Template Principle 1 -> I. Business-Readable Gherkin
  - Template Principle 2 -> II. Independent, Deterministic UI Scenarios
  - Template Principle 3 -> III. Stable Selectors and Environment Configuration
  - Template Principle 4 -> IV. Actor-Centered Screenplay Design
  - Template Principle 5 -> V. Explicit Assertions and Evidence-Driven Reporting
- Added sections:
  - Additional Constraints
  - Workflow & Quality Gates
- Removed sections:
  - None
- Templates requiring updates:
  - ✅ .specify/templates/plan-template.md
  - ✅ .specify/templates/spec-template.md
  - ✅ .specify/templates/tasks-template.md
  - ⚠ pending review: .specify/templates/commands/*.md (directory not present in repository)
  - ⚠ pending review: README.md and docs/quickstart.md (files not present in repository)
- Follow-up TODOs:
  - TODO(RATIFICATION_DATE): Original adoption date was not discoverable from the repository contents.
-->

# AUTO_FRONT_SCREENPLAY Constitution

## Core Principles

### I. Business-Readable Gherkin

Every automated behavior MUST be specified in business language that a product
owner or business analyst can review without translating technical details.
Given/When/Then steps MUST describe user intent, business data, and expected
outcomes. Step text MUST NOT expose selectors, waits, WebDriver commands, or
framework mechanics. This keeps the suite aligned with product behavior instead
of implementation noise.

### II. Independent, Deterministic UI Scenarios

Every feature under automation MUST include at least two independent UI
scenarios, with at least one positive flow and one negative flow. Each scenario
MUST establish its own preconditions, use isolated or resettable data, and run
without depending on execution order or outcomes from other scenarios.
Screenplay coverage MUST target business journeys different from the login
scenarios already automated with POM plus Page Factory unless an approved
migration plan explicitly retires the older coverage. This protects suite value,
avoids duplicate automation, and reduces flaky behavior.

### III. Stable Selectors and Environment Configuration

Locators MUST rely on stable hooks such as IDs, data attributes, accessibility
attributes, or other durable selectors agreed with the application team.
Absolute XPath, dynamic index-based selectors, generated CSS chains, and visual
positioning locators MUST NOT be introduced when a stable option exists. URLs,
credentials aliases, browser settings, timeouts, and environment-specific test
data MUST come from Serenity or Gradle configuration, environment variables, or
other versioned configuration mechanisms rather than hard-coded values. This
ensures maintainability across environments and UI changes.

### IV. Actor-Centered Screenplay Design

Screenplay code MUST model business actors, goals, and domain language.
Tasks MUST have a single responsibility and compose reusable Interactions
instead of embedding low-level WebDriver logic repeatedly. Questions MUST own
state retrieval, and assertions MUST consume those Questions instead of reading
UI state inline from step definitions. Direct driver manipulation outside the
project's approved Screenplay abstractions MUST be treated as a design defect.
This preserves readability, reuse, and a stable automation architecture.

### V. Explicit Assertions and Evidence-Driven Reporting

Every scenario MUST finish with explicit business assertions that state what is
being verified and why it matters. Passing because no exception occurred is not
an acceptable oracle. Serenity reports MUST use meaningful actor names, task
names, and narrative so a failed execution is diagnosable from the report
without reproducing locally. Configured evidence, including the report steps and
any captured screenshots or attachments, MUST support root-cause analysis and
communicate the business impact of a failure.

## Additional Constraints

- The standard automation stack for this repository is Java, Gradle, Serenity
  BDD, Cucumber, Selenium WebDriver, and the Screenplay pattern.
- New automation MUST preserve a clear separation among feature files, step
  definitions, user interface targets, tasks, interactions, questions, and
  supporting models or utilities.
- Arbitrary sleeps MUST NOT be committed. Synchronization MUST be explicit,
  intention-revealing, and encapsulated in reusable abstractions when needed.
- Feature proposals and implementation plans MUST identify the stable selectors,
  environment inputs, and test data strategy required to keep scenarios
  independent and deterministic.

## Workflow & Quality Gates

- Specifications MUST define at least two independent acceptance scenarios per
  feature and identify which scenario is positive and which is negative.
- Specifications and plans MUST confirm that the proposed Screenplay journeys do
  not duplicate the login behavior already covered with POM plus Page Factory.
- Implementation MUST start from Gherkin, then map to Screenplay actors,
  tasks, interactions, questions, and explicit assertions.
- Code review MUST reject changes that introduce brittle selectors, hard-coded
  environment values, mixed responsibilities inside tasks, or assertions hidden
  in incidental side effects.
- A change is not complete until the relevant Gradle and Serenity execution path
  passes and the generated Serenity report remains understandable to a reviewer
  who did not write the automation.

## Governance

This constitution overrides conflicting local practices for UI automation work
in this repository. Amendments MUST be proposed in a pull request or equivalent
change review that includes the constitutional diff, the semantic version bump
rationale, and any template or workflow updates required to keep downstream
artifacts aligned.

Versioning follows semantic rules for governance: MAJOR for incompatible
principle removals or redefinitions, MINOR for new principles or materially
expanded obligations, and PATCH for clarifications that do not change expected
behavior. Compliance review MUST occur in every feature spec, implementation
plan, tasks list, and pull request touching automation. Non-compliant work MUST
be blocked until the implementation is corrected or the constitution is amended.

**Version**: 1.0.0 | **Ratified**: TODO(RATIFICATION_DATE): Original adoption date not found in repository history | **Last Amended**: 2026-03-20
