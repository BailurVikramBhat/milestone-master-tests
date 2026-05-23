@ui @auth
Feature: Authentication

  @functional @regression
  Scenario: Login page displays the expected product copy
    Given I am on the login page
    Then the Milestone Master login copy is displayed

  @functional @regression
  Scenario: Login form validates required credentials
    Given I am on the login page
    When I submit the login form without credentials
    Then I should see required credential validation

  @functional @regression
  Scenario: Login form validates invalid email format
    Given I am on the login page
    When I enter invalid email "not-an-email"
    And I submit the login form
    Then I should see invalid email validation

  @functional @regression
  Scenario: Login rejects invalid credentials
    Given I am on the login page
    When I login with invalid credentials
    Then I should see invalid credentials feedback

  @smoke
  Scenario: User can login and logout
    Given I am on the login page
    When I login as the configured smoke user
    Then the dashboard is displayed
    When I confirm logout
    Then I should be back on the login page
