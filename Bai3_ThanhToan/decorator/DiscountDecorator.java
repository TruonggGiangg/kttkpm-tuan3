package decorator;

// Concrete Decorator: Mã giảm giá (giảm 10%)
public class DiscountDecorator extends PaymentDecorator {
    private double discountPercent; // Phần trăm giảm giá

    public DiscountDecorator(PaymentComponent payment, double discountPercent) {
        super(payment);
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateTotal(double amount) {
        double subtotal = wrappedPayment.calculateTotal(amount);
        return subtotal - (subtotal * discountPercent / 100);
    }

    @Override
    public String getDescription() {
        return wrappedPayment.getDescription() + " + Giam gia (" + discountPercent + "%)";
    }
}
