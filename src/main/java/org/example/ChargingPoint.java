package org.example;




public class ChargingPoint {
    private int cpID;
    private ChargingPointType type;
    private OperationState operationState;

    private Location location;


    public ChargingPoint(int cpID, ChargingPointType type, Location location) {
        this.cpID = cpID;
        this.type = type;
        this.location = location;

        this.operationState = OperationState.OPERATIONAL_FREE;
    }


    public OperationState viewState() {
        return this.operationState;
    }

    public ChargingPointType viewType() {
        return this.type;
    }

    public int getCpID() {
        return cpID;
    }

    public String getLocationName() {
        return this.location.getName();
    }

    public Location getLocation() {
        return this.location;
    }


    public void setOperationState(OperationState operationState) {
        this.operationState = operationState;
    }
}