public class IdleState implements ElevatorState{
    @Override
    public void handleRequest(Elevator elevator, Request request) {
        if(request.floor() > elevator.getCurrentFloor()) {
            elevator.getUpRequests().add(request.floor());
        } else {
            elevator.getDownRequests().add(request.floor());
        }
    }

    @Override
    public void move(Elevator elevator) {

        if(elevator.getUpRequests().isEmpty() && elevator.getDownRequests().isEmpty()) {
            return;
        }

        if(!elevator.getUpRequests().isEmpty() && elevator.getDownRequests().isEmpty()) {
            elevator.setState(new MovingUpState());
            return;
        }

        if(!elevator.getDownRequests().isEmpty() && elevator.getUpRequests().isEmpty()) {
            elevator.setState(new MovingDownState());
            return;
        }

        int nearestUpRequest = elevator.getUpRequests().first();
        int nearestDownRequest = elevator.getDownRequests().first();
        int distanceFromNearestUpFloor = Math.abs(elevator.getCurrentFloor() - nearestUpRequest);
        int distanceFromNearestDownFloor = Math.abs(elevator.getCurrentFloor() - nearestDownRequest);

        if(distanceFromNearestUpFloor > distanceFromNearestDownFloor) {
            elevator.setState(new MovingUpState());
        } else {
            elevator.setState(new MovingDownState());
        }
    }

    @Override
    public Direction getDirection() {
        return Direction.IDLE;
    }
}
