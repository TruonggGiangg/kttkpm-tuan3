package decorator;

// Component Interface: Định nghĩa interface cho thanh toán
public interface PaymentComponent {
    double calculateTotal(double amount);
    String getDescription();
}
