import java.util.Collection;

public class NearestSelectionStrategy implements ElevatorSelectionStrategy{
    @Override
    public Elevator getElevator(Collection<Elevator> elevators, Request request) {

        // First we check if there are any elevators approaching towards the floor of hall call and which is moving in the direction of the request
        // If not found, we look at the idle elevators and allocate the nearest idle elevator
        // If an elevator with above conditions not found, just get an elevator which is the nearest.

        Elevator bestElevator = null;
        int minDistance = Integer.MAX_VALUE;

        for (Elevator elevator : elevators) {
            if (elevator.getDirection() == request.direction()
                    &&
                    (
                            (elevator.getDirection() == Direction.UP && request.floor() > elevator.getCurrentFloor())
                                    ||
                                    (elevator.getDirection() == Direction.DOWN && request.floor() < elevator.getCurrentFloor())
                    )
                    ||
                    elevator.getDirection() == Direction.IDLE
            ) {
                int dist = Math.abs(elevator.getCurrentFloor() - request.floor());
                if (dist < minDistance) {
                    minDistance = dist;
                    bestElevator = elevator;
                }
            }
        }
        if (bestElevator != null) {
            return bestElevator;
        }

        for (Elevator elevator : elevators) {
            int dist = Math.abs(elevator.getCurrentFloor() - request.floor());
            if (dist < minDistance) {
                minDistance = dist;
                bestElevator = elevator;
            }
        }
        return bestElevator;
    }
}
