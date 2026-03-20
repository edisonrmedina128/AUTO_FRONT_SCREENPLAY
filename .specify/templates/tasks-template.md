---

description: "Task list template for feature implementation"
---

# Tasks: [FEATURE NAME]

**Input**: Design documents from `/specs/[###-feature-name]/`
**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Tests**: In this repository, automation scenarios are the product. Define the
required Gherkin, Screenplay, and verification tasks for every user story.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- **Automation project**: `src/test/java/` and `src/test/resources/` at
  repository root
- Java packages typically include `tasks/`, `interactions/`, `questions/`,
  `stepdefinitions/`, `userinterfaces/`, and related support code
- Feature files typically live under `src/test/resources/features/`
- Paths shown below assume a Gradle + Serenity + Cucumber + Screenplay layout

<!-- 
  ============================================================================
  IMPORTANT: The tasks below are SAMPLE TASKS for illustration purposes only.
  
  The /speckit.tasks command MUST replace these with actual tasks based on:
  - User stories from spec.md (with their priorities P1, P2, P3...)
  - Feature requirements from plan.md
  - Entities from data-model.md
  - Endpoints from contracts/
  
  Tasks MUST be organized by user story so each story can be:
  - Implemented independently
  - Tested independently
  - Delivered as an MVP increment
  
  DO NOT keep these sample tasks in the generated tasks.md file.
  ============================================================================
-->

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization and basic structure

- [ ] T001 Create or confirm the Gradle + Serenity + Cucumber project structure
- [ ] T002 Configure environment-aware execution inputs in `serenity.conf`,
      `serenity.properties`, or Gradle properties
- [ ] T003 [P] Establish package locations for `tasks`, `interactions`,
      `questions`, `stepdefinitions`, and `userinterfaces`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure that MUST be complete before ANY user story can be implemented

**⚠️ CRITICAL**: No user story work can begin until this phase is complete

Examples of foundational tasks (adjust based on your project):

- [ ] T004 Define the actor ability setup and shared hooks for browser sessions
- [ ] T005 [P] Identify stable selectors or target abstractions for the feature
- [ ] T006 [P] Create shared interactions or waiting helpers without arbitrary
      sleeps
- [ ] T007 Create shared questions/assertion helpers for business verifications
- [ ] T008 Configure Serenity reporting expectations and required evidence
- [ ] T009 Setup deterministic test data and environment configuration management

**Checkpoint**: Foundation ready - user story implementation can now begin in parallel

---

## Phase 3: User Story 1 - [Title] (Priority: P1) 🎯 MVP

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own]

### Tests for User Story 1 ⚠️

> **NOTE: Write the Gherkin FIRST, ensure it expresses a business journey, and
> capture at least one positive or negative flow required by the specification**

- [ ] T010 [US1] Create or update the business-readable feature file in
      `src/test/resources/features/[name].feature`
- [ ] T011 [US1] Define explicit acceptance assertions for the journey,
      including expected negative or positive outcomes

### Implementation for User Story 1

- [ ] T012 [P] [US1] Model or extend Screenplay targets in
      `src/test/java/.../userinterfaces/`
- [ ] T013 [P] [US1] Implement reusable interactions or questions in
      `src/test/java/.../interactions/` or `src/test/java/.../questions/`
- [ ] T014 [US1] Implement a single-responsibility task in
      `src/test/java/.../tasks/`
- [ ] T015 [US1] Map Gherkin to Screenplay in
      `src/test/java/.../stepdefinitions/`
- [ ] T016 [US1] Externalize required environment values and test data inputs
- [ ] T017 [US1] Validate Serenity report readability and captured evidence

**Checkpoint**: At this point, User Story 1 should be fully functional and testable independently

---

## Phase 4: User Story 2 - [Title] (Priority: P2)

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own]

### Tests for User Story 2 ⚠️

- [ ] T018 [US2] Create or update the business-readable feature file in
      `src/test/resources/features/[name].feature`
- [ ] T019 [US2] Define explicit acceptance assertions for the journey,
      including the complementary positive or negative flow

### Implementation for User Story 2

- [ ] T020 [P] [US2] Model or extend Screenplay targets in
      `src/test/java/.../userinterfaces/`
- [ ] T021 [P] [US2] Implement reusable interactions or questions in
      `src/test/java/.../interactions/` or `src/test/java/.../questions/`
- [ ] T022 [US2] Implement a single-responsibility task in
      `src/test/java/.../tasks/`
- [ ] T023 [US2] Map Gherkin to Screenplay in
      `src/test/java/.../stepdefinitions/`

**Checkpoint**: At this point, User Stories 1 AND 2 should both work independently

---

## Phase 5: User Story 3 - [Title] (Priority: P3)

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own]

### Tests for User Story 3 ⚠️

- [ ] T024 [US3] Create or update the business-readable feature file in
      `src/test/resources/features/[name].feature`
- [ ] T025 [US3] Define explicit acceptance assertions for the journey

### Implementation for User Story 3

- [ ] T026 [P] [US3] Model or extend Screenplay targets in
      `src/test/java/.../userinterfaces/`
- [ ] T027 [P] [US3] Implement reusable interactions or questions in
      `src/test/java/.../interactions/` or `src/test/java/.../questions/`
- [ ] T028 [US3] Implement a single-responsibility task and step mapping in
      `src/test/java/.../tasks/` and `src/test/java/.../stepdefinitions/`

**Checkpoint**: All user stories should now be independently functional

---

[Add more user story phases as needed, following the same pattern]

---

## Phase N: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories

- [ ] TXXX [P] Review duplicated logic and extract reusable Screenplay
      interactions or questions
- [ ] TXXX Remove brittle selectors and confirm stable target naming
- [ ] TXXX Re-check environment configuration and data isolation
- [ ] TXXX Review Serenity report readability and evidence quality
- [ ] TXXX Run the relevant Gradle automation command and inspect results

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS all user stories
- **User Stories (Phase 3+)**: All depend on Foundational phase completion
  - User stories can then proceed in parallel (if staffed)
  - Or sequentially in priority order (P1 → P2 → P3)
- **Polish (Final Phase)**: Depends on all desired user stories being complete

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational (Phase 2) - No dependencies on other stories
- **User Story 2 (P2)**: Can start after Foundational (Phase 2) - May integrate with US1 but should be independently testable
- **User Story 3 (P3)**: Can start after Foundational (Phase 2) - May integrate with US1/US2 but should be independently testable

### Within Each User Story

- Business-readable Gherkin MUST be written before Screenplay implementation
- Targets and reusable interactions/questions before composite tasks
- Tasks before step definitions that orchestrate them
- Explicit assertions before final report review
- Story complete before moving to next priority

### Parallel Opportunities

- All Setup tasks marked [P] can run in parallel
- All Foundational tasks marked [P] can run in parallel (within Phase 2)
- Once Foundational phase completes, all user stories can start in parallel (if team capacity allows)
- All tests for a user story marked [P] can run in parallel
- Models within a story marked [P] can run in parallel
- Different user stories can be worked on in parallel by different team members

---

## Parallel Example: User Story 1

```bash
# Launch all foundational reusable components together:
Task: "Model stable UI targets in src/test/java/.../userinterfaces/"
Task: "Implement shared interactions in src/test/java/.../interactions/"
Task: "Implement shared questions in src/test/java/.../questions/"

# Launch User Story 1 implementation after Gherkin is ready:
Task: "Implement single-responsibility task in src/test/java/.../tasks/"
Task: "Map Gherkin to step definitions in src/test/java/.../stepdefinitions/"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational (CRITICAL - blocks all stories)
3. Complete Phase 3: User Story 1
4. **STOP and VALIDATE**: Test User Story 1 independently
5. Deploy/demo if ready

### Incremental Delivery

1. Complete Setup + Foundational → Foundation ready
2. Add User Story 1 → Test independently → Deploy/Demo (MVP!)
3. Add User Story 2 → Test independently → Deploy/Demo
4. Add User Story 3 → Test independently → Deploy/Demo
5. Each story adds value without breaking previous stories

### Parallel Team Strategy

With multiple developers:

1. Team completes Setup + Foundational together
2. Once Foundational is done:
   - Developer A: User Story 1
   - Developer B: User Story 2
   - Developer C: User Story 3
3. Stories complete and integrate independently

---

## Notes

- [P] tasks = different files, no dependencies
- [Story] label maps task to specific user story for traceability
- Each user story should be independently completable and testable
- Ensure the complete task list covers at least two independent scenarios with
  one positive and one negative flow
- Verify new Screenplay coverage does not duplicate existing login automation
- Commit after each task or logical group
- Stop at any checkpoint to validate story independently
- Avoid: vague tasks, same file conflicts, cross-story dependencies that break independence
