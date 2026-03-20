Feature: Waiter access and protected navigation
  As the restaurant workshop team
  I want protected waiter access to behave predictably
  So that waiter ordering and access control stay covered with Screenplay automation

  @waiter @positive
  Scenario: Submit a waiter order through the visible UI flow
    Given the workshop waiter environment is ready for seeded ordering
    When the team member signs in through the visible login experience
    And the team member selects the seeded available table
    And the team member adds the seeded products to the active order
    And the team member submits the active waiter order
    Then the waiter order is confirmed through the business success signals

  @waiter @negative
  Scenario: Redirect an unauthenticated visitor away from protected waiter content
    Given an unauthenticated visitor starts a fresh browser session
    When the visitor requests the protected waiter route directly
    Then the visitor is redirected back to the login experience
