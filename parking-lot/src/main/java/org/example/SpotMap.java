package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SpotMap {

    private String spotIdentifier = "S";
    private final Map<String, Boolean> spotOccupancyMap = new HashMap<>();
    private final Map<VehicleType, List<Spot>> spotMap = new HashMap<>();

    public SpotMap() {
        int k = 1;
        for(VehicleType type: VehicleType.values()) {
            spotMap.put(type, new ArrayList<>());
            for(int i=0; i<3; i++) {
                String id = spotIdentifier+k;
                Spot spot = new Spot(id);
                spotMap.get(type).add(spot);
                spotOccupancyMap.put(id, false);
                k++;
            }
        }
    }

    public Spot getSpot(VehicleType vehicleType) {
        for(Spot i: spotMap.get(vehicleType)) {
            if(spotOccupancyMap.get(i.getSpotId()) == true) {
                continue;
            }
            spotOccupancyMap.put(i.getSpotId(), true);
            return i;
        }
        return null;
    }

    public void freeSpot(String spotId) {
        if(spotOccupancyMap.containsKey(spotId)) {
            spotOccupancyMap.put(spotId, false);
            System.out.println("Spot " + spotId + " is vacant now.");
            return;
        }
        System.out.println("Spot " + spotId + " not found.");
    }
}
