import java.time.LocalDateTime;

public class SeatLock {

    private LocalDateTime expiresAt;

    public SeatLock(Long minutes) {
        this.expiresAt = LocalDateTime.now().plusMinutes(minutes);
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Long minutes) {
        this.expiresAt = LocalDateTime.now().plusMinutes(minutes);
    }
}
