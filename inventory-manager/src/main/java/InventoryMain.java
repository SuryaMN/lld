import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class InventoryMain {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ProductLockRegistry lockRegistry = new ProductLockRegistry();
        InventoryManager manager = new InventoryManager(lockRegistry);
        manager.addWarehouse("W1", lockRegistry);
        manager.addWarehouse("W2", lockRegistry);
        String productId = "1";

        manager.addStock(productId, "W1", 5);

        manager.addAlertConfig(productId, "W1", 5, "console");

        manager.removeStock(productId, "W1", 1);

        Runnable runnable1 = () -> manager.addStock(productId, "W1", 10);
        Runnable runnable2 = () -> manager.removeStock(productId, "W1", 3);

        ExecutorService service = Executors.newFixedThreadPool(2);
        Future<?> f1 = service.submit(runnable1);
        Future<?> f2 = service.submit(runnable2);
        service.shutdown();

        // Wait for tasks to complete
        f1.get();
        f2.get();

        int qty = manager.getProductAvailability(productId).values().stream().mapToInt(Integer::intValue).sum();
        System.out.println("Final quantity of product " + productId + " = " + qty);

        manager.transferStock(productId, "W1", "W2", 10);
        for(Map.Entry<String, Integer> entry : manager.getProductAvailability(productId).entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
