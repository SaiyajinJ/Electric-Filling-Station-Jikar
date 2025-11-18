@Infrastructure
Feature: Infrastructure Management
  As an operator (Owner), I want to be able to manage the infrastructure (locations and charging points).

  Scenario: A new location is created
    Given an administrator
    When the administrator creates a new location "Regensburg Arcaden" with the address "Arcadenstraße 1"
    Then a location with ID 1 and name "Regensburg Arcaden" should exist in the system

  Scenario: A new charging point (Charger) is added to a location
    Given an administrator
    And an existing location with ID 1
    When the administrator adds a new charging point of type "AC" to location 1
    Then the charging point with ID 1 should exist in the system
    And charging point 1 should be associated with location 1
    And the new charging point's status should be "OPERATIONAL_FREE"

  Scenario: The status of a charging point is read
    Given an administrator
    And an existing charging point with ID 1 and status "OPERATIONAL_FREE"
    When the administrator reads the status of charging point 1
    Then the returned status should be "OPERATIONAL_FREE"