public class AlertConfig {

    private final int stock;
    private final AlertListener listener;

    public AlertConfig(int stock, AlertListener listener) {
        this.stock = stock;
        this.listener = listener;
    }

    public void fireAlert(String warehouseId, String productId, int updatedStock) {
        if(updatedStock < stock) {
            listener.onLowStock(warehouseId, productId, updatedStock);
        }
    }
}
