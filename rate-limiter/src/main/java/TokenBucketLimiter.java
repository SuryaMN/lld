import java.util.concurrent.ConcurrentHashMap;

public class TokenBucketLimiter implements RateLimiter {

    private final int capacity;
    private final int refillRatePerSecond;
    private final ConcurrentHashMap<String, TokenBucket> tokensPerClientId;

    public TokenBucketLimiter(int capacity, int refillRatePerSecond) {
        this.capacity = capacity;
        this.refillRatePerSecond = refillRatePerSecond;
        this.tokensPerClientId = new ConcurrentHashMap<>();
    }

    @Override
    public RateLimitResult processRequest(String endpoint, String clientId) {

        TokenBucket bucket = tokensPerClientId.computeIfAbsent(clientId, k -> new TokenBucket(capacity, System.currentTimeMillis()));
        RateLimitResult result;
        synchronized (bucket) {
            long elapsedTime = System.currentTimeMillis() - bucket.lastRefillTime;
            int newTokens = (int) (elapsedTime * refillRatePerSecond / 1000);
            bucket.tokens = Math.min(capacity, bucket.tokens + newTokens);
            if(newTokens > 0) {
                bucket.lastRefillTime = System.currentTimeMillis();
            }

            if(bucket.tokens > 0) {
                bucket.tokens--;
                result =  new RateLimitResult(true, null);
                System.out.println("[" + Thread.currentThread().getName() + "] Request by " + clientId + " to " + endpoint + " allowed");
            } else {
                long retryAfterMs = 1000 - elapsedTime;
                result =  new RateLimitResult(false, retryAfterMs);
                System.out.println("[" + Thread.currentThread().getName() + "] Request by " + clientId + " to " + endpoint + " denied. Try again after " + retryAfterMs + " ms");

            }
        }
        return result;
    }

    private static class TokenBucket {
        int tokens;
        long lastRefillTime;

        public TokenBucket(int tokens, long lastRefillTime) {
            this.tokens = tokens;
            this.lastRefillTime = lastRefillTime;
        }
    }
}
