package decorator;

// Concrete Component: Thanh toán cơ bản
public class BasicPayment implements PaymentComponent {

    @Override
    public double calculateTotal(double amount) {
        return amount; // Trả đúng số tiền gốc
    }

    @Override
    public String getDescription() {
        return "Thanh toan co ban";
    }
}
