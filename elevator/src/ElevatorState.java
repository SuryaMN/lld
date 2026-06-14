public interface ElevatorState {

    void handleRequest(Elevator elevator, Request request);
    void move(Elevator elevator);
    Direction getDirection();
}
