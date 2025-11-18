@ClientRegistration
Feature: Account Management
  As a client, I want to manage my account to register and see my data.

  Scenario: A new client registers successfully
    Given a new client with the email "new.client@mail.com" and the name "John Doe"
    When the client registers with the CustomerManager
    Then a client with ID 1 and email "new.client@mail.com" should exist in the system
    And the client's balance should be 0.0

  Scenario: A client tops up their prepaid account
    Given an existing client with ID 1 and a balance of 0.0
    When the client tops up their account with 50.0
    Then the balance for the client with ID 1 should now be 50.0

  Scenario: A client with insufficient funds is checked
    Given an existing client with ID 1 and a balance of 10.0
    When the system checks the prepaid amount for a charge of 15.0
    Then the prepaid amount check should fail

  Scenario: A client with sufficient funds is checked
    Given an existing client with ID 1 and a balance of 20.0
    When the system checks the prepaid amount for a charge of 15.0
    Then the prepaid amount check should succeed