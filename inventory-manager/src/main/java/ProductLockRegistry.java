import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class ProductLockRegistry {
    private final ConcurrentHashMap<String, ReentrantLock> productLocks = new ConcurrentHashMap<>();

    public ReentrantLock getLock(String warehouseId, String productId) {
        return productLocks.computeIfAbsent(warehouseId+"-"+productId, k -> new ReentrantLock());
    }
}
