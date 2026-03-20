package strategy;

// Context cho Strategy Pattern
public class OrderProcessor {
    private OrderProcessingStrategy strategy;

    public OrderProcessor(OrderProcessingStrategy strategy) {
        this.strategy = strategy;
    }

    // Thay đổi strategy tại runtime
    public void setStrategy(OrderProcessingStrategy strategy) {
        this.strategy = strategy;
    }

    // Thực thi strategy hiện tại
    public void executeStrategy(String orderId, String customerName, double totalAmount) {
        strategy.process(orderId, customerName, totalAmount);
    }
}
