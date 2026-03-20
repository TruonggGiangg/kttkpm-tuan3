package strategy;

// Strategy Interface: Chiến lược phương thức thanh toán
public interface PaymentStrategy {
    void pay(double amount);
    String getMethodName();
}
