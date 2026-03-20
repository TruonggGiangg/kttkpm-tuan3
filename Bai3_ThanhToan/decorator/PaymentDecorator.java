package decorator;

// Abstract Decorator: Lớp trừu tượng cho các payment decorator
public abstract class PaymentDecorator implements PaymentComponent {
    protected PaymentComponent wrappedPayment;

    public PaymentDecorator(PaymentComponent payment) {
        this.wrappedPayment = payment;
    }

    @Override
    public double calculateTotal(double amount) {
        return wrappedPayment.calculateTotal(amount);
    }

    @Override
    public String getDescription() {
        return wrappedPayment.getDescription();
    }
}
