import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class Show {
    private Screen screen;
    private Movie movie;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Map<String, Ticket> tickets;
    private final ConcurrentHashMap<String, ReentrantLock> seatLockMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, SeatLock> activeLocks = new ConcurrentHashMap<>();
    private final long timeoutMinutes = 10L;

    public Show(Screen screen, Movie movie, LocalDateTime startTime, LocalDateTime endTime) {
        this.screen = screen;
        this.movie = movie;
        this.startTime = startTime;
        this.endTime = endTime;
        this.tickets = new HashMap<>();
    }

    public boolean acquireSeatLock(List<String> seatIds) {
        List<String> sortedSeatIds = new ArrayList<>(seatIds);
        Collections.sort(sortedSeatIds); // To avoid deadlock
        List<ReentrantLock> acquiredLocks = new ArrayList<>();
        try{
            System.out.println("[ " + Thread.currentThread().getName() + " ] " + "Trying to acquire lock");
            // Acquire execution lock
            for(String seatId: sortedSeatIds) {
                ReentrantLock lock = seatLockMap.computeIfAbsent(seatId, k -> new ReentrantLock());
                if(lock.tryLock()) {
                    System.out.println("[ " + Thread.currentThread().getName() + " ] " + "Lock acquired on " + seatId);
                    acquiredLocks.add(lock);
                } else {
                    System.out.println("[ " + Thread.currentThread().getName() + " ] " + "Failed to acquire lock on seatId - " + seatId);
                    return false;
                }
            }

            // Acquire business lock
            for(String seatId: sortedSeatIds) {
                if(activeLocks.containsKey(seatId)) {
                    SeatLock lock = activeLocks.get(seatId);
                    if(lock.getExpiresAt().isAfter(LocalDateTime.now())) {
                        System.out.println("[ " + Thread.currentThread().getName() + " ] " + "Seats on hold. Try some other seats");
                        return false;
                    }
                }
            }

            for(String seatId: sortedSeatIds) {
                activeLocks.put(seatId, new SeatLock(timeoutMinutes));
                System.out.println("[ " + Thread.currentThread().getName() + " ] " + "Seat " + seatId + " locked for " + timeoutMinutes + " minutes");
            }

            return true;

        } catch (Exception e) {
            System.out.println("[ " + Thread.currentThread().getName() + " ] " + "Failed to acquired locks - " + e);
            return false;
        } finally {
            for(ReentrantLock lock: acquiredLocks) {
                lock.unlock();
            }
        }
    }

    public void confirmBooking(List<String> seatIds) {
        List<String> sortedSeatIds = new ArrayList<>(seatIds);
        Collections.sort(sortedSeatIds); // To avoid deadlock

        for(String seatId: sortedSeatIds) {
            ReentrantLock lock = seatLockMap.computeIfAbsent(seatId, k -> new ReentrantLock());
            lock.lock();
            try {
                SeatLock seatLock = activeLocks.get(seatId);
                if (seatLock == null) {
                    return;
                }
                activeLocks.remove(seatId);
                System.out.println("[ " + Thread.currentThread().getName() + " ] " + "Seat " + seatId + " unlocked");
            } finally {
                lock.unlock();
            }
        }
    }


    public Screen getScreen() {
        return screen;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Map<String, Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(Map<String, Ticket> tickets) {
        this.tickets = tickets;
    }
}
