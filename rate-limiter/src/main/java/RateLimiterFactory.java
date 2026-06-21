import java.util.Map;

public class RateLimiterFactory {

    public static RateLimiter createLimiter(Map<String, Object> config) {

        if(config.get("limiter") == "TokenBucketLimiter") {
            Map<String, Object> params = (Map<String, Object>) config.get("params");
            return new TokenBucketLimiter((int) params.get("capacity"), (int) params.get("refillRatePerSecond"));
        }
        return null;
    }
}
