package org.example;
import java.util.ArrayList;
import java.util.List;


public class Location {
    private int locationID;
    private String name;
    private String address;


    private List<ChargingPoint> chargingPoints;


    public Location(int locationID, String name, String address) {
        this.locationID = locationID;
        this.name = name;
        this.address = address;
        this.chargingPoints = new ArrayList<>();
    }

    public void addChargingPoint(ChargingPoint cp) {
        this.chargingPoints.add(cp);
    }

    public int getLocationID() {
        return locationID;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public List<ChargingPoint> getChargingPoints() {
        return chargingPoints;
    }
}