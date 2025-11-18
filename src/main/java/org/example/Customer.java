package org.example;

public class Customer extends User {
    private String email;
    private double balance;

    public Customer(int userID, String username, String passwordHash, String email) {
        super(userID, username, passwordHash);
        this.email = email;
        this.balance = 0.0;
    }


    public void register() {
        System.out.println("Customer " + getUsername() + " registered.");
    }

    public void topUpBalance(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }

    public void viewInvoiceStatus() {
        System.out.println("Viewing invoice status for " + getUsername());
    }

    public double getBalance() {
        return balance;
    }

    public int getCustomerID() {
        return getUserID();
    }

    public String getEmail() {
        return email;
    }
}
