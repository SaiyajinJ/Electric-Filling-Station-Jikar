package org.example;

import java.time.LocalDateTime;

public class ChargingSession {
    private int sessionId;
    private Customer customer;
    private ChargingPoint chargingPoint;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private boolean active;


    public ChargingSession(int sessionId, Customer customer, ChargingPoint chargingPoint) {
        this.sessionId = sessionId;
        this.customer = customer;
        this.chargingPoint = chargingPoint;
        this.startTime = LocalDateTime.now();
        this.active = true; // Die Sitzung ist bei Erstellung sofort aktiv
    }


    public void stopSession() {
        this.active = false;
        this.endTime = LocalDateTime.now();
        // Preisberechnung
    }



    public int getSessionId() {
        return sessionId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ChargingPoint getChargingPoint() {
        return chargingPoint;
    }


    public boolean isActive() {
        return active;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }
}