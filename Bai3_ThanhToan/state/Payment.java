package state;

// Context: Giao dịch thanh toán - giữ tham chiếu đến trạng thái hiện tại
public class Payment {
    private PaymentState currentState;
    private String paymentId;
    private double amount;
    private String customerName;

    public Payment(String paymentId, String customerName, double amount) {
        this.paymentId = paymentId;
        this.customerName = customerName;
        this.amount = amount;
        this.currentState = new PendingState(); // Mặc định: Chờ xử lý
    }

    // Thay đổi trạng thái
    public void setState(PaymentState state) {
        this.currentState = state;
    }

    // Thực thi hành vi theo trạng thái hiện tại
    public void process() {
        currentState.handle(this);
    }

    // Getters
    public String getPaymentId() { return paymentId; }
    public double getAmount() { return amount; }
    public String getCustomerName() { return customerName; }
    public String getCurrentStateName() { return currentState.getStateName(); }
}
