package org.example;


public class Main {

    public static void main(String[] args) {
        System.out.println("E-Filling Station Management");

        //Main Klasse zum ausführen

        InfrastructureManager infraManager = new InfrastructureManager();
        CustomerManager customerManager = new CustomerManager();


        System.out.println("\nCreate Locations");
        Location loc1 = infraManager.createLocation("Regensburg Arcaden", "Arcadenstraße 1");
        Location loc2 = infraManager.createLocation("München HBF", "Bahnhofsplatz 1");
        System.out.println("Location created: " + loc1.getName());
        System.out.println("Location created: " + loc2.getName());

        System.out.println("\nCreate Charging Points");
        ChargingPoint cp1 = infraManager.createChargingPoint(ChargingPointType.DC, loc1.getLocationID());
        ChargingPoint cp2 = infraManager.createChargingPoint(ChargingPointType.AC, loc1.getLocationID());
        System.out.println("Charging Point " + cp1.getCpID() + " (DC) on location '" + cp1.getLocationName() + "' created.");
        System.out.println("Status CP1: " + cp1.viewState());


        System.out.println("\nRegister Clients");
        Customer cust1 = customerManager.addCustomer("max.mustermann", "pass123", "max@mail.com");
        System.out.println("Client created: " + cust1.getUsername() + " (ID: " + cust1.getCustomerID() + ")");

        System.out.println("\nTest Prepaid balance");
        System.out.println("Current balance: " + cust1.getBalance());


        boolean check1 = customerManager.checkPrepaidAmount(cust1.getCustomerID(), 10.0);
        if (check1) {
            System.out.println("Check if balance is more than 10.00 EUR = success");
        } else {
            System.out.println("Check if balance is more than 10.0 EUR = failed");
        }


        cust1.topUpBalance(50.0);
        System.out.println("Charge 50.00 EUR. new balance =" + cust1.getBalance());


        boolean check2 = customerManager.checkPrepaidAmount(cust1.getCustomerID(), 40.0);
        if (check2) {
            System.out.println("Check if balance is more than 10.00 EUR = success");
        } else {
            System.out.println("Check if balance is more than 10.0 EUR = failed");
        }


        System.out.println("\n End. ");
    }
}