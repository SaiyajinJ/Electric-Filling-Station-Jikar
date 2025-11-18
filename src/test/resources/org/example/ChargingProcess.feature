@Charging
Feature: Charging Process Management
  As a client, I want to start and stop a charging process
  to charge my electric vehicle.

  Scenario: A client starts a charging process successfully
    Given an existing client "client@mail.com" with ID 1 and a balance of 50.0
    And an existing, free charging point with ID 1
    # 'When' bezieht sich auf den Kunden/CP aus 'Given'
    When the client starts charging at charging point 1
    Then the status of charging point 1 should be "OPERATIONAL_BUSY"
    And a charging session with ID 1 should be active for client 1

  Scenario: A client stops a charging process successfully
    Given an active charging session with ID 1 for client 1 at charging point 1
    # 'When' bezieht sich auf die Session aus 'Given'
    When the client stops the charging session 1
    Then the status of charging point 1 should be "OPERATIONAL_FREE"
    And the charging session 1 should be completed

  Scenario: A client fails to start charging due to insufficient funds
    Given an existing client "lowfunds@mail.com" with ID 2 and a balance of 5.0
    And an existing, free charging point with ID 2
    # 'When' bezieht sich auf den Kunden/CP aus 'Given'
    When the client attempts to start charging at charging point 2 with a pre-check of 10.0
    Then the charging process should fail
    And the status of charging point 2 should remain "OPERATIONAL_FREE"

  Scenario: A client fails to start charging at a busy point
    Given an existing client "client@mail.com" with ID 1 and a balance of 50.0
    And an existing, busy charging point with ID 1 and status "OPERATIONAL_BUSY"
    # 'When' bezieht sich auf den Kunden/CP aus 'Given'
    When the client attempts to start charging at charging point 1
    Then the charging process should fail
    And the status of charging point 1 should remain "OPERATIONAL_BUSY"