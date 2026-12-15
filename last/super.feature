Feature: Front page and admin navigation

  Scenario: Visit the privacy policy and check the admin panel
    Given I open the front page
    When I scroll to the bottom and click the privacy policy link
    Then the privacy policy opens at "/privacy" in the same window
    When I go back using the browser
    Then the front page is displayed at the top
    When I click the admin link
    Then the admin login form is displayed
    When I log in as the administrator
    And I click Create without filling in the room form
    Then a red error alert contains "Failed to create room"
    When I click Messages
    Then the messages page is displayed at "/admin/message"
    When I click Front Page
    Then the front page is displayed
