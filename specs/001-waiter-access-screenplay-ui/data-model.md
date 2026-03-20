# Data Model: Waiter Access and Protected Navigation Validation

## Overview

This feature models the automation domain needed to drive and verify two
independent UI scenarios against the existing `../FoodTech-Front2` frontend.
The model focuses on actor state, environment inputs, protected navigation, and
observable waiter-order outcomes.

## Entities

### TeamMember

- **Purpose**: Represents the authenticated restaurant user in the positive
  waiter-order scenario.
- **Fields**:
  - `displayName`: business-readable actor name shown in Serenity reports
  - `emailOrUsername`: login identifier supplied at runtime
  - `password`: runtime secret supplied externally
  - `entryMode`: must be `REAL_LOGIN`
- **Validation Rules**:
  - Credentials must come from environment-backed configuration, not from code.
  - Entry mode cannot be demo or pre-authenticated session state.

### Visitor

- **Purpose**: Represents the unauthenticated actor in the negative scenario.
- **Fields**:
  - `displayName`: report-friendly actor name
  - `sessionState`: must be `UNAUTHENTICATED`
  - `targetRoute`: must be `/mesero`
- **Validation Rules**:
  - Scenario must start with a fresh browser session and no prior auth token.

### EnvironmentProfile

- **Purpose**: Captures execution-time inputs for the workshop environment.
- **Fields**:
  - `baseUrl`: frontend entry URL
  - `browser`: Serenity-managed browser name
  - `waitTimeoutSeconds`: default explicit wait timeout
  - `seededDataProfile`: logical fixture profile name
  - `credentialsAlias`: external credential reference
- **Validation Rules**:
  - `baseUrl` must be defined per environment.
  - `seededDataProfile` must point to resettable workshop data.
  - Timeout values must support deterministic waits without fixed sleeps.

### ProtectedRouteAccess

- **Purpose**: Describes the navigation contract for protected-content access.
- **Fields**:
  - `requestedRoute`: `/mesero`
  - `expectedRedirectRoute`: `/login`
  - `protectedContentMarker`: waiter module marker that must stay hidden
  - `loginContentMarker`: visible login experience marker
- **Validation Rules**:
  - Protected content marker must not be visible during redirect validation.
  - Redirect route and login marker must both confirm the negative outcome.

### TableFixture

- **Purpose**: Represents the seeded table used in the positive scenario.
- **Fields**:
  - `tableNumber`: business-facing table identifier such as `A1`
  - `selectorKey`: stable table selector key
  - `expectedInitialStatus`: `DISPONIBLE`
  - `expectedFinalStatus`: `OCUPADA`
- **Validation Rules**:
  - The selected table must be available at scenario start.
  - The table must become unavailable after successful submission.

### ProductFixture

- **Purpose**: Represents a deterministic menu item added to the order.
- **Fields**:
  - `name`: business-visible product name
  - `type`: menu category
  - `selectorKey`: stable selector key
  - `quantity`: required quantity in the order summary
- **Validation Rules**:
  - At least two seeded products must be used in the scenario.
  - Product names must match visible menu entries in the frontend.

### ActiveOrder

- **Purpose**: Represents the in-progress waiter order before submission.
- **Fields**:
  - `selectedTable`: linked `TableFixture`
  - `products`: linked `ProductFixture[]`
  - `expectedItemCount`: derived total quantity
  - `summaryVisible`: whether the active order badge/list is present
- **Validation Rules**:
  - Cannot be submitted without a selected table.
  - Must include at least two known products before submission.

### OrderConfirmationSignal

- **Purpose**: Captures the successful outcome the automation must assert.
- **Fields**:
  - `alertText`: visible browser alert content after submission
  - `confirmedTableNumber`: table number echoed in the success message
  - `tasksCreated`: numeric value echoed in the success message
  - `orderSummaryCleared`: boolean state after accepting the alert
- **Validation Rules**:
  - Success requires alert visibility plus in-page state updates.
  - The order summary must no longer show the submitted products afterward.

## Relationships

- `TeamMember` uses one `EnvironmentProfile`.
- `Visitor` uses one fresh `EnvironmentProfile` session without credentials.
- `ActiveOrder` belongs to one `TeamMember` and one `TableFixture`.
- `ActiveOrder` contains two or more `ProductFixture` entries.
- `OrderConfirmationSignal` is produced from one submitted `ActiveOrder`.
- `ProtectedRouteAccess` belongs to the `Visitor` scenario only.

## State Transitions

### Positive Scenario State Flow

1. `UNAUTHENTICATED` → `LOGIN_PAGE_VISIBLE`
2. `LOGIN_PAGE_VISIBLE` → `WAITER_ROUTE_VISIBLE`
3. `WAITER_ROUTE_VISIBLE` → `TABLE_SELECTED`
4. `TABLE_SELECTED` → `ORDER_IN_PROGRESS`
5. `ORDER_IN_PROGRESS` → `SUBMISSION_IN_PROGRESS`
6. `SUBMISSION_IN_PROGRESS` → `ALERT_VISIBLE`
7. `ALERT_VISIBLE` → `TABLE_OCCUPIED_AND_ORDER_CLEARED`

### Negative Scenario State Flow

1. `UNAUTHENTICATED` → `DIRECT_ROUTE_REQUESTED`
2. `DIRECT_ROUTE_REQUESTED` → `LOGIN_REDIRECTED`
3. `LOGIN_REDIRECTED` → `PROTECTED_CONTENT_HIDDEN`

## Derived Assertions

- `Waiter route visible` is derived from the waiter route URL plus waiter-module
  markers such as the table selector or waiter station heading.
- `Login page visible` is derived from the login route plus login-form markers.
- `Table occupied` is derived from the table status text/attribute change.
- `Order summary cleared` is derived from the absence of active-order items and
  the return of the empty-order state.
