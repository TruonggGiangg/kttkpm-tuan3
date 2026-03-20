package decorator;

// Concrete Decorator: Phí xử lý (cộng thêm 2.5%)
public class ProcessingFeeDecorator extends PaymentDecorator {
    private static final double FEE_RATE = 0.025; // 2.5%

    public ProcessingFeeDecorator(PaymentComponent payment) {
        super(payment);
    }

    @Override
    public double calculateTotal(double amount) {
        double subtotal = wrappedPayment.calculateTotal(amount);
        return subtotal + (subtotal * FEE_RATE);
    }

    @Override
    public String getDescription() {
        return wrappedPayment.getDescription() + " + Phi xu ly (2.5%)";
    }
}
