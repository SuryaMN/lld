import java.util.Collection;

public interface ElevatorSelectionStrategy {

    Elevator getElevator(Collection<Elevator> elevators, Request request);
}
