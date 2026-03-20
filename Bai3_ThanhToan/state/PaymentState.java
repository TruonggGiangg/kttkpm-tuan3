package state;

// Interface State: Định nghĩa trạng thái giao dịch thanh toán
public interface PaymentState {
    void handle(Payment payment);
    String getStateName();
}
