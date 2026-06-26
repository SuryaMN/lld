import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class Warehouse {

    private final String id;
    private final Map<String, Integer> inventory;

    private final Map<String, List<AlertConfig>> alertConfigMap;

    private final ProductLockRegistry lockRegistry;

    public Warehouse(String id, ProductLockRegistry lockRegistry) {
        this.id = id;
        this.alertConfigMap = new HashMap<>();
        this.inventory = new HashMap<>();
        this.lockRegistry = lockRegistry;
    }

    public boolean addStock(String productId, int quantity) {
        ReentrantLock lock = lockRegistry.getLock(this.id, productId);
        lock.lock();
        int updatedQty;
        try {
            if(!inventory.containsKey(productId)) {
                inventory.put(productId, 0);
            }
            int currentQty = inventory.get(productId);
            inventory.put(productId, currentQty+quantity);
            System.out.println("Qty: " + currentQty + " + " + quantity + " = " + (currentQty+quantity));
            updatedQty = inventory.get(productId);
        } catch (Exception e) {
            System.out.println("An error occurred - " + e);
            throw e;
        } finally {
            lock.unlock();
        }

        // Alerts are intentionally fired after releasing the lock to avoid lock contention
        // as it might involve I/O operations
        fireAlerts(this.id, productId, updatedQty);
        return true;
    }

    public boolean removeStock(String productId, int quantity) {
        ReentrantLock lock = lockRegistry.getLock(this.id, productId);
        lock.lock();
        int updatedQty;
        try {
            if(!inventory.containsKey(productId)) {
                System.out.println("Product with id " + productId + " doesn't exist.");
                return false;
            }
            int currentQty = inventory.get(productId);
            if(currentQty - quantity < 0) {
                System.out.println("Stock for product id - " + productId + " not sufficient");
                return false;
            }
            inventory.put(productId, currentQty-quantity);
            System.out.println("Qty: " + currentQty + " - " + quantity + " = " + (currentQty-quantity));
            updatedQty = inventory.get(productId);
        } catch (Exception e) {
            System.out.println("An error occurred - " + e);
            throw e;
        } finally {
            lock.unlock();
        }

        // Alerts are intentionally fired after releasing the lock to avoid lock contention
        // as it might involve I/O operations
        fireAlerts(this.id, productId, updatedQty);
        return true;
    }

    public int getQuantity(String productId) {
        return inventory.getOrDefault(productId, 0);
    }

    public String getId() {
        return id;
    }

    public void addAlertConfig(String productId, AlertConfig config) {
        if(!alertConfigMap.containsKey(productId)) {
            alertConfigMap.put(productId, new ArrayList<>());
        }
        alertConfigMap.get(productId).add(config);
    }

    public void fireAlerts(String warehouseId, String productId, int updatedStock) {
        List<AlertConfig> alerts = alertConfigMap.get(productId);
        if(alerts == null) {
            return;
        }
        for(AlertConfig alert: alerts) {
            alert.fireAlert(warehouseId, productId, updatedStock);
        }
    }

}
