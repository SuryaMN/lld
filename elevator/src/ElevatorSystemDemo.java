public class ElevatorSystemDemo {

    public static void main(String[] args) throws InterruptedException {

        ElevatorController controller = new ElevatorController();

        // Hall call floor 7
        String elevatorId = controller.requestElevator(7, Direction.DOWN);


        // Hall call floor 10
        Thread.sleep(3000);
        String elevatorId2 = controller.requestElevator(5, Direction.UP);

        // Internal button press to floor 5
        Thread.sleep(3000);
        controller.selectFloor(elevatorId2, 10);

        // Internal button press to floor 2
        Thread.sleep(8000);
        controller.selectFloor(elevatorId, 2);
    }
}
