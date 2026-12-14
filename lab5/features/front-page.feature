Feature: Front page availability
  Smoke check that the Restful Booker front page is available

  Scenario: Open the front page
    Given the Restful Booker application is available
    When I open the front page
    Then the front page is displayed
    And the admin link is visible
