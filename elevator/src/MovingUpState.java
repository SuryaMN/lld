public class MovingUpState implements ElevatorState {
    @Override
    public void handleRequest(Elevator elevator, Request request) {
        //INTERNAL requests
        if(request.source() == RequestSource.INTERNAL) {
            if(request.floor() > elevator.getCurrentFloor()) {
                elevator.getUpRequests().add(request.floor());
            } else {
                elevator.getDownRequests().add(request.floor());
            }
            return;
        }

        //EXTERNAL requests
        if(request.direction() == Direction.UP && request.floor() >= elevator.getCurrentFloor()) {
            elevator.getUpRequests().add(request.floor());
        } else {
            elevator.getDownRequests().add(request.floor());
        }
    }

    @Override
    public void move(Elevator elevator) {
        if(elevator.getUpRequests().isEmpty()) {
            elevator.setState(new IdleState());
            return;
        }

        int nextFloor = elevator.getUpRequests().first();
        if(elevator.getCurrentFloor() == nextFloor) {
            elevator.getUpRequests().removeFirst();
            System.out.println("E"+elevator.getId() + ": Doors are opening......Doors are closing");
        }

        if(!elevator.getUpRequests().isEmpty()) {
            elevator.setCurrentFloor(elevator.getCurrentFloor()+1);
            System.out.println("E"+elevator.getId() + ": Reached " + elevator.getCurrentFloor());
        } else {
            elevator.setState(new IdleState());
        }
    }

    @Override
    public Direction getDirection() {
        return Direction.UP;
    }
}
