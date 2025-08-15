Feature: Login Functionality

Background: 
Given user is on the login page
  
  
  Scenario Outline: Validating login functionality with multiple data 
    When user enters username "<username>" and password "<password>"
    And clicks on login button
    Then user should land on dashboard
    And close the browser

    Examples:
      | username | password |
      | Admin    | admin123 |
      | Admin123 | wrong123 |
      | Admin1   | admin123 |
      | Null     | Null     |