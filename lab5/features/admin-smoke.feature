@smoke
Feature: Admin panel login smoke suite
  Smoke suite for the admin login page: the page opens and shows the login
  form, a successful login reaches the admin panel, and the main admin
  elements are displayed after login.

  Scenario: Admin login page opens and shows the login form
    Given the admin login page is open
    Then the username field is displayed
    And the password field is displayed
    And the login button is displayed

  Scenario: Successful login with valid credentials
    Given the admin login page is open
    When I log in with username "admin" and password "password"
    Then the admin rooms page is displayed at "/admin/rooms"

  Scenario: Main admin elements are displayed after login
    Given I am logged in as the administrator
    Then the room listing is displayed
    And the create room button is displayed
    And the messages link is displayed
