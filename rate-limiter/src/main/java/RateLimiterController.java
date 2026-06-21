import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

public class RateLimiterController {

    private final Map<String, RateLimiter> endpointLimitersMap;

    public RateLimiterController() {
        endpointLimitersMap = new HashMap<>();

        // Should be parsed from JSON, but doing it for simplicity
        Map<String, Object> config = new HashMap<>();
        config.put("endpoint", "/demo");
        config.put("limiter", "TokenBucketLimiter");
        Map<String, Object> params = new HashMap<>();
        params.put("capacity", 10);
        params.put("refillRatePerSecond", 1);
        config.put("params", params);

        RateLimiter rateLimiter = RateLimiterFactory.createLimiter(config);
        endpointLimitersMap.put((String)config.get("endpoint"), rateLimiter);
    }

    public RateLimitResult processRequest(String endpoint, String clientId) {
        RateLimiter rateLimiter = endpointLimitersMap.get(endpoint);
        return rateLimiter.processRequest(endpoint, clientId);
    }
}
