package strategy;

// Context cho Strategy Pattern: Bộ xử lý thanh toán
public class PaymentProcessor {
    private PaymentStrategy strategy;

    public PaymentProcessor(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    // Thay đổi phương thức thanh toán tại runtime
    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    // Thực hiện thanh toán
    public void processPayment(double amount) {
        System.out.println("Phuong thuc thanh toan: " + strategy.getMethodName());
        strategy.pay(amount);
    }
}
