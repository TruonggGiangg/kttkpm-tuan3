package strategy;

// Strategy Interface: Định nghĩa phương thức xử lý đơn hàng
public interface OrderProcessingStrategy {
    void process(String orderId, String customerName, double totalAmount);
}
