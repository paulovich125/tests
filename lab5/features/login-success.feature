Feature: Admin panel login
  Smoke check that the administrator can log in
  to the Restful Booker admin panel

  Scenario: Successful login with valid credentials
    Given the admin login page is open
    When I log in with username "admin" and password "password"
    Then the rooms page is displayed
