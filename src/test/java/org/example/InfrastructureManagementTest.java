package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class InfrastructureManagementTest {

    private InfrastructureManager infraManager;
    private Location currentLocation;
    private ChargingPoint currentChargingPoint;
    private OperationState retrievedState;

    @Given("an administrator")
    public void an_administrator() {
        infraManager = new InfrastructureManager();
    }

    @When("the administrator creates a new location {string} with the address {string}")
    public void the_administrator_creates_a_new_location_with_the_address(String name, String address) {
        currentLocation = infraManager.createLocation(name, address);
    }

    @Then("a location with ID {int} and name {string} should exist in the system")
    public void a_location_with_id_and_name_should_exist_in_the_system(int id, String name) {
        Location found = infraManager.getLocationById(id);
        assertNotNull(found);
        assertEquals(name, found.getName());
        assertEquals(id, found.getLocationID());
    }

    @Given("an existing location with ID {int}")
    public void an_existing_location_with_id(int id) {
        int nextId = 1;
        while (infraManager.getLocationById(nextId) != null) nextId++;
        while (nextId < id) {
            infraManager.createLocation("Dummy", "Dummy");
            nextId++;
        }
        currentLocation = infraManager.createLocation("Test Location", "Test St. 1");
        assertEquals(id, currentLocation.getLocationID());
    }

    @When("the administrator adds a new charging point of type {string} to location {int}")
    public void the_administrator_adds_a_new_charging_point_of_type_to_location(String type, int locationId) {
        ChargingPointType cpType = ChargingPointType.valueOf(type);
        currentChargingPoint = infraManager.createChargingPoint(cpType, locationId);
    }

    @Then("the charging point with ID {int} should exist in the system")
    public void the_charging_point_with_id_should_exist_in_the_system(int id) {
        ChargingPoint found = infraManager.getChargingPointById(id);
        assertNotNull(found);
        assertEquals(id, found.getCpID());
    }

    @Then("charging point {int} should be associated with location {int}")
    public void charging_point_should_be_associated_with_location(int cpId, int locationId) {
        assertEquals(locationId, currentChargingPoint.getLocation().getLocationID());
        assertTrue(currentLocation.getChargingPoints().contains(currentChargingPoint));
    }

    // +++ NEUE METHODE (HIER HINZUFÜGEN) +++
    // Diese Methode passt zu dem geänderten Gherkin-Step
    @Then("the new charging point's status should be {string}")
    public void the_new_charging_point_s_status_should_be(String statusString) {
        OperationState expectedState = OperationState.valueOf(statusString);
        assertNotNull(currentChargingPoint, "currentChargingPoint was not set in the 'When' step");
        assertEquals(expectedState, currentChargingPoint.viewState());
    }


    @Given("an existing charging point with ID {int} and status {string}")
    public void an_existing_charging_point_with_status(int id, String status) {
        // ID-Padding
        int nextId = 1;
        while (infraManager.getChargingPointById(nextId) != null) nextId++;
        while (nextId < id) {
            Location loc = infraManager.createLocation("Dummy", "Dummy");
            infraManager.createChargingPoint(ChargingPointType.AC, loc.getLocationID());
            nextId++;
        }

        Location loc = infraManager.createLocation("Test", "Test");
        currentChargingPoint = infraManager.createChargingPoint(ChargingPointType.AC, loc.getLocationID());

        OperationState state = OperationState.valueOf(status);
        currentChargingPoint.setOperationState(state);

        assertEquals(id, currentChargingPoint.getCpID());
        assertEquals(state, infraManager.getChargingPointById(id).viewState());
    }

    @When("the administrator reads the status of charging point {int}")
    public void the_administrator_reads_the_status_of_charging_point(int id) {
        retrievedState = infraManager.getChargingPointById(id).viewState();
    }

    @Then("the returned status should be {string}")
    public void the_returned_status_should_be(String status) {
        assertEquals(OperationState.valueOf(status), retrievedState);
    }
}