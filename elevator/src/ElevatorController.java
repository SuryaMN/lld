import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ElevatorController {
    private final Map<String, Elevator> elevators;
    private final ElevatorSelectionStrategy selectionStrategy;
    private final ExecutorService executorService;

    public ElevatorController() {
        this.elevators = new HashMap<>();
        for(int i=1; i<=3; i++) {
            elevators.put(String.valueOf(i), new Elevator(String.valueOf(i)));
        }
        this.selectionStrategy = new NearestSelectionStrategy();
        this.executorService = Executors.newFixedThreadPool(elevators.size());
        for(Elevator elevator: elevators.values()) {
            executorService.submit(elevator);
        }
        System.out.println("Elevator service started");
    }

    public String requestElevator(int floor, Direction direction) {
        Request request = new Request(RequestSource.EXTERNAL, direction, floor);
        Elevator bestElevator = selectionStrategy.getElevator(elevators.values(), request);
        bestElevator.addRequest(request);
        System.out.println("E"+bestElevator.getId() + " assigned for request " + request);
        return bestElevator.getId();
    }

    public void selectFloor(String elevatorId, int floor) {
        Request request = new Request(RequestSource.INTERNAL, Direction.IDLE, floor);
        Elevator elevator = elevators.get(elevatorId);
        if(elevator == null) {
            System.out.println("Invalid elevator id " + elevatorId);
            return;
        }
        elevator.addRequest(request);
    }
}
