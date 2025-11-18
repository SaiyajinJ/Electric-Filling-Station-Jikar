package org.example;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class InfrastructureManager {


    private Map<Integer, Location> locations = new HashMap<>();
    private Map<Integer, ChargingPoint> chargingPoints = new HashMap<>();
    private int nextLocationId = 1;
    private int nextCpId = 1;


    public Location createLocation(String name, String address) {
        int id = nextLocationId++;
        Location location = new Location(id, name, address);
        locations.put(id, location);
        return location;
    }

    public Location getLocationById(int id) {
        return locations.get(id);
    }

    public ChargingPoint getChargingPointById(int id) {
        return chargingPoints.get(id);
    }


    public ChargingPoint createChargingPoint(ChargingPointType type, int locationId) {
        Location location = getLocationById(locationId);
        if (location == null) {
            throw new IllegalArgumentException("Location not found");
        }

        int id = nextCpId++;
        ChargingPoint cp = new ChargingPoint(id, type, location);
        chargingPoints.put(id, cp);


        location.addChargingPoint(cp);

        return cp;
    }


    public List<Location> getAvailableLocations() {
        return locations.values().stream().collect(Collectors.toList());
    }

    public String readCPLocation(int cpId) {
        ChargingPoint cp = getChargingPointById(cpId);
        return (cp != null) ? cp.getLocationName() : null;
    }
}