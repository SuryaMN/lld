public class MovingDownState implements ElevatorState{
    @Override
    public void handleRequest(Elevator elevator, Request request) {
        //INTERNAL requests
        if(request.source() == RequestSource.INTERNAL) {
            if(request.floor() > elevator.getCurrentFloor()) {
                elevator.getUpRequests().add(request.floor());
            } else {
                elevator.getDownRequests().add(request.floor());
            }
        }

        //EXTERNAL requests
        if(request.direction() == Direction.DOWN && request.floor() <= elevator.getCurrentFloor()) {
            elevator.getDownRequests().add(request.floor());
        } else {
            elevator.getUpRequests().add(request.floor());
        }
    }

    @Override
    public void move(Elevator elevator) {
        if(elevator.getDownRequests().isEmpty()) {
            elevator.setState(new IdleState());
            return;
        }

        int nextFloor = elevator.getDownRequests().first();
        if(elevator.getCurrentFloor() == nextFloor) {
            elevator.getDownRequests().removeFirst();
            System.out.println("E"+elevator.getId() + ": Reached " + nextFloor + ". Doors are opening......Doors are closing");
        }

        if(!elevator.getDownRequests().isEmpty()) {
            elevator.setCurrentFloor(elevator.getCurrentFloor()-1);
            System.out.println("E"+elevator.getId() + ": Reached " + elevator.getCurrentFloor());
        } else {
            elevator.setState(new IdleState());
        }
    }

    @Override
    public Direction getDirection() {
        return Direction.DOWN;
    }
}
