package org.example;

import java.util.HashMap;
import java.util.Map;


public class CustomerManager {

    private Map<Integer, Customer> customers = new HashMap<>();
    private int nextCustomerId = 1;

    //neuen Kunden Registrieren
    public Customer addCustomer(String username, String password, String email) {
        int id = nextCustomerId++;
        Customer customer = new Customer(id, username, password, email);
        customers.put(id, customer);
        customer.register();
        return customer;
    }

    public Customer getCustomerById(int id) {
        return customers.get(id);
    }

    // genug Guthaben vorhanden?
    public boolean checkPrepaidAmount(int customerId, double requiredAmount) {
        Customer customer = getCustomerById(customerId);
        if (customer == null) {
            return false;
        }
        return customer.getBalance() >= requiredAmount;
    }
}