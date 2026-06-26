public class ConsoleLogAlertListener implements AlertListener{
    @Override
    public void onLowStock(String warehouseId, String productId, int stock) {
        System.out.println("Alert! Low stock for product id - " + productId + " in warehouse id - " + warehouseId + " Stock quantity = " + stock);
    }
}
