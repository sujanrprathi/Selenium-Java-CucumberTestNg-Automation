Feature: Login

  As a user I should be able to login to Parabank site with valid credentials

  Scenario: Valid login
    When user logs in with username "john" and password "demo"
    Then dashboard should be displayed