package org.example;

public class Ticket {
    private String id;
    private String vehicleId;
    private String spotId;
    private int entryTime;

    public Ticket(String id, String vehicleId, String spotId, int entryTime) {
        this.id = id;
        this.vehicleId = vehicleId;
        this.spotId = spotId;
        this.entryTime = entryTime;
    }

    public String getId() {
        return id;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getSpotId() {
        return spotId;
    }

    public int getEntryTime() {
        return entryTime;
    }
}
