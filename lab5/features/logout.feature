Feature: Admin panel logout
  Smoke check that the administrator can log out
  and is returned to the front page

  Scenario: Logout from the admin panel
    Given I am logged in to the admin panel
    When I press the Logout button
    Then I am returned to the front page
