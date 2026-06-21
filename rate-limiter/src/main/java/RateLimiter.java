public interface RateLimiter {
    RateLimitResult processRequest(String endpoint, String clientId);
}
