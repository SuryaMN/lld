import java.util.TreeSet;

public class Elevator implements Runnable{

    private final String id;
    private int currentFloor;
    private ElevatorState state;
    private final TreeSet<Integer> upRequests;
    private final TreeSet<Integer> downRequests;

    public Elevator(String id) {
        this.id = id;
        this.currentFloor = 0;
        this.state = new IdleState();
        this.upRequests = new TreeSet<>();
        this.downRequests = new TreeSet<>((a,b) -> b-a);
    }

    public void addRequest(Request request) {
        System.out.println("E"+this.getId() + ": Request " + request + " added");
        this.state.handleRequest(this, request);
    }

    public String getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public ElevatorState getState() {
        return state;
    }

    public void setState(ElevatorState state) {
        this.state = state;
    }

    public TreeSet<Integer> getUpRequests() {
        return upRequests;
    }

    public TreeSet<Integer> getDownRequests() {
        return downRequests;
    }

    public Direction getDirection() {
        return this.state.getDirection();
    }

    @Override
    public void run() {
        while(true) {
            this.state.move(this);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
