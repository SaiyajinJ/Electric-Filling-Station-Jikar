package org.example;

import java.util.HashMap;
import java.util.Map;

public class ChargingService {
    private CustomerManager customerManager;
    private InfrastructureManager infraManager;

    private Map<Integer, ChargingSession> activeSessions;
    private int nextSessionId = 1;

    public ChargingService(CustomerManager customerManager, InfrastructureManager infraManager) {
        this.customerManager = customerManager;
        this.infraManager = infraManager;
        this.activeSessions = new HashMap<>();
    }

    public ChargingSession startCharge(int customerId, int cpId, double preCheckAmount) {
        Customer customer = customerManager.getCustomerById(customerId);
        ChargingPoint chargingPoint = infraManager.getChargingPointById(cpId);

        // check if customer and charging point exist
        if (customer == null || chargingPoint == null) {
            System.err.println("Error: Customer or charging point not found.");
            return null;
        }

        // If charging point is busy
        if (chargingPoint.viewState() != OperationState.OPERATIONAL_FREE) {
            System.err.println("Charging process failed: Charging point " + cpId + " is busy.");
            return null;
        }

        // If the balance is insufficient
        if (!customerManager.checkPrepaidAmount(customerId, preCheckAmount)) {
            System.err.println("Charging process failed: Balance (check " + preCheckAmount + ") is insufficient.");
            return null;
        }

        // If the code has executed up to this point, change the charging point state
        chargingPoint.setOperationState(OperationState.OPERATIONAL_BUSY);

        // create new session
        int sessionId = nextSessionId++;
        ChargingSession newSession = new ChargingSession(sessionId, customer, chargingPoint);

        // Store session in the map of active sessions
        activeSessions.put(sessionId, newSession);

        System.out.println("Charging process (Session " + sessionId + ") started successfully.");
        return newSession;
    }

    public void stopCharge(int sessionId) {

        // Get active session
        ChargingSession session = activeSessions.get(sessionId);

        if (session == null || !session.isActive()) {
            // If session does not exist or is stopped
            System.err.println("Error stopping: Session " + sessionId + " not active.");
            return;
        }

        // Stop the session
        session.stopSession();

        // Set charging point to "FREE"
        ChargingPoint chargingPoint = session.getChargingPoint();
        chargingPoint.setOperationState(OperationState.OPERATIONAL_FREE);

        // Remove session from the list of *active* sessions
        activeSessions.remove(sessionId);

        // (Future step: Create invoice / charge amount)

        System.out.println("Charging process (Session " + sessionId + ") finished. Charging point " + chargingPoint.getCpID() + " is free again.");
    }
}