package org.example;

import java.util.HashMap;
import java.util.Map;

public class ParkingLotController {

    private final SpotMap spotMap = new SpotMap();
    private final Map<String, Ticket> ticketMap = new HashMap<>();
    private final Map<String, Vehicle> vehicleMap = new HashMap<>();
    private final FeeCalculationStrategy feeCalculationStrategy = new FixedFeeCalculationStrategy();

    private final String ticketIdentifier = "T";
    private int ticketSeq = 1;
    private int time = 1;

    public synchronized Ticket entry(String vehicleId, VehicleType type) {
        Spot spot = spotMap.getSpot(type);
        if(spot == null) {
            System.out.println("Parking is full. Sorry for the inconvenience");
            return null;
        }

        Vehicle vehicle = new Vehicle(vehicleId, type);
        vehicleMap.put(vehicleId, vehicle);

        System.out.println("Found spot " + spot.getSpotId());

        // Create ticket
        String ticketId = ticketIdentifier + ticketSeq++;
        Ticket ticket = new Ticket(ticketId, vehicle.getVehicleID(), spot.getSpotId(), time++);
        ticketMap.put(ticketId, ticket);
        return ticket;
    }

    public void exit(String ticketId) {
        if(!isValidTicket(ticketId)) {
            System.out.println("Not a valid ticket!!");
            return;
        }
        Ticket ticket = ticketMap.get(ticketId);
        double fee = calculateFee(ticket);
        System.out.println("Fee for ticket id - " + ticketId + " and vehicle no. - " + ticket.getVehicleId() + " = " + fee);
        String spotId = ticket.getSpotId();
        spotMap.freeSpot(spotId);
        ticketMap.remove(ticket.getId());
        System.out.println("Thanks for visiting!");
    }


    private boolean isValidTicket(String ticketId) {
        return ticketMap.containsKey(ticketId);
    }

    public double calculateFee(Ticket ticket) {
        return feeCalculationStrategy.calculateFee(ticket, time++);
    }

}
