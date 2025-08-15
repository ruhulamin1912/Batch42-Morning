@SmokeTest
Feature: Login functionality 


Scenario Outline: LogIn testing functionality with multiple data 

Given user navigate to the login page 
When user enter <username> and <password>
And user click on the Login button 
Then user login successfully 
And user close the browser 

Examples: 
|username    |password |
|Admin       |admin123 |
|Admin       |Wrong123 |
|WrongUser   |WrongPass|