package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class AccountManagementSteps {

    private CustomerManager customerManager;
    private Customer currentCustomer;
    private boolean checkResult;

    private String clientName;
    private String clientEmail;

    @Given("a new client with the email {string} and the name {string}")
    public void a_new_client_with_the_email_and_the_name(String email, String name) {
        customerManager = new CustomerManager();
        this.clientName = name;
        this.clientEmail = email;
    }

    @When("the client registers with the CustomerManager")
    public void the_client_registers_with_the_customer_manager() {
        currentCustomer = customerManager.addCustomer(this.clientName, "pass123", this.clientEmail);
    }

    @Then("a client with ID {int} and email {string} should exist in the system")
    public void a_client_with_id_and_email_should_exist_in_the_system(int id, String email) {
        Customer found = customerManager.getCustomerById(id);
        assertNotNull(found);
        assertEquals(email, found.getEmail());
        assertEquals(id, found.getCustomerID());
    }

    @Then("the client's balance should be {double}")
    public void the_client_s_balance_should_be(double balance) {
        assertEquals(balance, currentCustomer.getBalance());
    }

    @Given("an existing client with ID {int} and a balance of {double}")
    public void an_existing_client_with_id_and_a_balance_of(int id, double balance) {
        customerManager = new CustomerManager();
        currentCustomer = customerManager.addCustomer("Test User", "pass", "test@mail.com");
        if (balance > 0) {
            currentCustomer.topUpBalance(balance);
        }
        assertEquals(balance, currentCustomer.getBalance());
        assertEquals(id, currentCustomer.getCustomerID());
    }

    @When("the client tops up their account with {double}")
    public void the_client_tops_up_their_account_with(double amount) {
        currentCustomer.topUpBalance(amount);
    }

    @Then("the balance for the client with ID {int} should now be {double}")
    public void the_balance_for_the_client_with_id_should_now_be(int id, double balance) {
        assertEquals(balance, customerManager.getCustomerById(id).getBalance());
    }

    @When("the system checks the prepaid amount for a charge of {double}")
    public void the_system_checks_the_prepaid_amount_for_a_charge_of(double amount) {
        checkResult = customerManager.checkPrepaidAmount(currentCustomer.getCustomerID(), amount);
    }

    // KORRIGIERT: Annotation an Gherkin angepasst (ohne Klammern)
    @Then("the prepaid amount check should fail")
    public void the_prepaid_amount_check_should_fail() {
        assertFalse(checkResult);
    }

    // KORRIGIERT: Annotation an Gherkin angepasst (ohne Klammern)
    @Then("the prepaid amount check should succeed")
    public void the_prepaid_amount_check_should_succeed() {
        assertTrue(checkResult);
    }
}