package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class ChargingProcessSteps {


    private CustomerManager customerManager;
    private InfrastructureManager infraManager;

    private ChargingService chargingService;


    private Customer currentCustomer;
    private ChargingPoint currentChargingPoint;
    private ChargingSession currentSession;
    private boolean chargeStartFailed;

    public ChargingProcessSteps() {
        this.customerManager = new CustomerManager();
        this.infraManager = new InfrastructureManager();
        this.chargingService = new ChargingService(customerManager, infraManager);
    }


    @Given("an existing client {string} with ID {int} and a balance of {double}")
    public void an_existing_client_with_id_and_a_balance_of(String email, int id, double balance) {
        int nextId = 1;
        while (customerManager.getCustomerById(nextId) != null) {
            nextId++;
        }
        while (nextId < id) {
            customerManager.addCustomer("dummy", "dummy", "dummy@mail.com");
            nextId++;
        }

        currentCustomer = customerManager.addCustomer("User " + id, "pass", email);
        if (balance > 0) {
            currentCustomer.topUpBalance(balance);
        }

        assertEquals(id, currentCustomer.getCustomerID());
        assertEquals(balance, currentCustomer.getBalance());
    }

    @Given("an existing, free charging point with ID {int}")
    public void an_existing_free_charging_point_with_id(int id) {
        int nextId = 1;
        while (infraManager.getChargingPointById(nextId) != null) {
            nextId++;
        }
        while (nextId < id) {
            Location dummyLoc = infraManager.createLocation("Dummy Loc", "Dummy");
            infraManager.createChargingPoint(ChargingPointType.AC, dummyLoc.getLocationID());
            nextId++;
        }

        Location loc = infraManager.createLocation("Test", "Test");
        currentChargingPoint = infraManager.createChargingPoint(ChargingPointType.AC, loc.getLocationID());
        currentChargingPoint.setOperationState(OperationState.OPERATIONAL_FREE);

        assertEquals(id, currentChargingPoint.getCpID());
        assertEquals(OperationState.OPERATIONAL_FREE, currentChargingPoint.viewState());
    }


    @When("the client starts charging at charging point {int}")
    public void the_client_starts_charging_at_charging_point(int cpId) {
        this.currentSession = chargingService.startCharge(this.currentCustomer.getCustomerID(), cpId, 0.0);
        this.chargeStartFailed = (this.currentSession == null);
    }

    @Then("the status of charging point {int} should be {string}")
    public void the_status_of_charging_point_should_be(int cpId, String status) {
        OperationState expectedState = OperationState.valueOf(status);
        ChargingPoint cp = infraManager.getChargingPointById(cpId);
        assertNotNull(cp, "Ladesäule mit ID " + cpId + " wurde nicht im infraManager gefunden!");
        assertEquals(expectedState, cp.viewState());
    }

    @Then("a charging session with ID {int} should be active for client {int}")
    public void a_charging_session_with_id_should_be_active_for_client(int sessionId, int customerId) {
        assertNotNull(currentSession);
        assertEquals(this.currentCustomer.getCustomerID(), currentSession.getCustomer().getCustomerID());
        assertTrue(currentSession.isActive());
    }

    @Given("an active charging session with ID {int} for client {int} at charging point {int}")
    public void an_active_charging_session_with_id_for_client_at_charging_point(int sessionId, int customerId, int cpId) {
        an_existing_client_with_id_and_a_balance_of("client@mail.com", customerId, 50.0);
        an_existing_free_charging_point_with_id(cpId);

        this.currentSession = chargingService.startCharge(this.currentCustomer.getCustomerID(), cpId, 0.0);

        assertNotNull(this.currentSession, "Ladevorgang konnte im Given-Schritt nicht gestartet werden");
        assertEquals(OperationState.OPERATIONAL_BUSY, currentChargingPoint.viewState());
        assertTrue(this.currentSession.isActive());
    }


    @When("the client stops the charging session {int}")
    public void the_client_stops_the_charging_session(int sessionId) {
        chargingService.stopCharge(sessionId);
    }

    @Then("the charging session {int} should be completed")
    public void the_charging_session_should_be_completed(int sessionId) {
        assertFalse(currentSession.isActive());
    }


    @When("the client attempts to start charging at charging point {int} with a pre-check of {double}")
    public void the_client_attempts_to_start_charging_at_charging_point_with_a_pre_check_of(int cpId, double preCheckAmount) {
        this.currentSession = chargingService.startCharge(this.currentCustomer.getCustomerID(), cpId, preCheckAmount);
        this.chargeStartFailed = (this.currentSession == null);
    }

    @Then("the charging process should fail")
    public void the_charging_process_should_fail() {
        assertTrue(chargeStartFailed);
        assertNull(currentSession);
    }

    @Then("the status of charging point {int} should remain {string}")
    public void the_status_of_charging_point_should_remain(int cpId, String status) {
        the_status_of_charging_point_should_be(cpId, status);
    }


    @Given("an existing, busy charging point with ID {int} and status {string}")
    public void an_existing_busy_charging_point_with_id_status(int id, String status) {
        an_existing_free_charging_point_with_id(id);
        currentChargingPoint.setOperationState(OperationState.valueOf(status));
        assertEquals(id, currentChargingPoint.getCpID());
    }


    @When("the client attempts to start charging at charging point {int}")
    public void the_client_attempts_to_start_charging_at_charging_point(int cpId) {
        this.currentSession = chargingService.startCharge(this.currentCustomer.getCustomerID(), cpId, 0.0);
        this.chargeStartFailed = (this.currentSession == null);
    }
}