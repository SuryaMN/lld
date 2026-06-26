import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class InventoryManager {

    private final Map<String, Warehouse> warehouses;
    private final ProductLockRegistry lockRegistry;

    public InventoryManager(ProductLockRegistry lockRegistry) {
        this.warehouses = new HashMap<>();
        this.lockRegistry = lockRegistry;
    }

    public boolean addStock(String productId, String warehouseId, int quantity) {
        Warehouse warehouse = warehouses.get(warehouseId);
        return warehouse.addStock(productId, quantity);
    }

    public boolean removeStock(String productId, String warehouseId, int quantity) {
        Warehouse warehouse = warehouses.get(warehouseId);
        return warehouse.removeStock(productId, quantity);
    }

    public Map<String, Integer> getProductAvailability(String productId) {
        Map<String, Integer> stock = new HashMap<>();  // warehouse: productStock mapping
        for(Warehouse warehouse: warehouses.values()) {
            stock.put(warehouse.getId(), warehouse.getQuantity(productId));
        }
        return stock;
    }
    public boolean transferStock(String productId, String warehouseIdFrom, String warehouseIdTo,  int quantity) {

        Warehouse fromWarehouse = warehouses.get(warehouseIdFrom);
        Warehouse toWarehouse = warehouses.get(warehouseIdTo);

        if(fromWarehouse==null || toWarehouse==null) {
            System.out.println("Incorrect warehouse ids");
            return false;
        }

        // Consistent order of acquiring locks to avoid deadlock
        String first = warehouseIdFrom.compareTo(warehouseIdTo) < 0 ? warehouseIdFrom : warehouseIdTo;
        String second = warehouseIdFrom.compareTo(warehouseIdTo) < 0 ? warehouseIdTo : warehouseIdFrom;

        ReentrantLock firstLock = lockRegistry.getLock(first, productId);
        ReentrantLock secondLock = lockRegistry.getLock(second, productId);

        firstLock.lock();
        try{
            secondLock.lock();
            try {
                if(fromWarehouse.getQuantity(productId) < quantity) {
                    System.out.println("Insufficient quantity for product " + productId + " in warehouse " + fromWarehouse.getId());
                    return false;
                }

                fromWarehouse.removeStock(productId, quantity);
                toWarehouse.addStock(productId, quantity);
                System.out.println("Successfully transferred " + quantity + " items of product " + productId + " from " + warehouseIdFrom + " to " + warehouseIdTo);
            } finally {
                secondLock.unlock();
            }
        } finally {
            firstLock.unlock();
        }

        return true;

    }

    public void addAlertConfig(String productId, String warehouseId, int threshold, String listenerName) {
        Warehouse warehouse = warehouses.get(warehouseId);
        if(warehouse == null) {
            System.out.println("Incorrect warehouse id - " + warehouseId);
            return;
        }
        AlertListener listener = AlertListenerFactory.getListener(listenerName);
        if(listener == null) {
            System.out.println("No listener found with name - " + listenerName);
            return;
        }

        AlertConfig alert = new AlertConfig(threshold, listener);
        warehouse.addAlertConfig(productId, alert);
    }

    public void addWarehouse(String warehouseId, ProductLockRegistry lockRegistry) {
        warehouses.put(warehouseId, new Warehouse(warehouseId, lockRegistry));
    }
}
