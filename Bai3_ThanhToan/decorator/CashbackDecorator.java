package decorator;

// Concrete Decorator: Hoàn tiền (cashback 5%)
public class CashbackDecorator extends PaymentDecorator {
    private static final double CASHBACK_RATE = 0.05; // 5%

    public CashbackDecorator(PaymentComponent payment) {
        super(payment);
    }

    @Override
    public double calculateTotal(double amount) {
        double subtotal = wrappedPayment.calculateTotal(amount);
        return subtotal - (subtotal * CASHBACK_RATE);
    }

    @Override
    public String getDescription() {
        return wrappedPayment.getDescription() + " + Hoan tien (5%)";
    }
}
