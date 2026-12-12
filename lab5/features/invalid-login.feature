Feature: Admin panel login
  Smoke check that the admin panel does not let
  wrong credentials in

  Scenario Outline: Login with invalid credentials
    Given the admin login page is open
    When I log in with username "<username>" and password "<password>"
    Then the error message "Invalid credentials" is displayed

    Examples:
      | username | password  |
      | admin    | wrongpass |
      | unknown  | password  |
