package strategy;

// Concrete Strategy: Thanh toán bằng PayPal
public class PayPalPayment implements PaymentStrategy {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.println("[PayPal] Thanh toan " + amount + " VND");
        System.out.println("  -> Tai khoan PayPal: " + email);
        System.out.println("  -> Giao dich thanh cong!");
        System.out.println();
    }

    @Override
    public String getMethodName() {
        return "PayPal";
    }
}
