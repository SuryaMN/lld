package org.example;

public class Main {
    public static void main(String[] args) {

        ParkingLotController controller = new ParkingLotController();
        Ticket ticket1 = controller.entry("V101",VehicleType.CAR);
        Ticket ticket2 = controller.entry("V102",VehicleType.CAR);
        Ticket ticket3 = controller.entry("V103",VehicleType.MOTORCYCLE);
        controller.exit(ticket2.getId());
        controller.exit(ticket1.getId());
        controller.exit(ticket3.getId());
    }
}