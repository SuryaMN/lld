public class RateLimitResult {

    private boolean allowed;
    private Long retryAfterMs;

    public RateLimitResult(boolean allowed, Long retryAfterMs) {
        this.allowed = allowed;
        this.retryAfterMs = retryAfterMs;
    }

    public boolean isAllowed() {
        return allowed;
    }

    public Long getRetryAfterMs() {
        return retryAfterMs;
    }
}
