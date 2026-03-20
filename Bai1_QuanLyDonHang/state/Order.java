package state;

// Context: Lớp đơn hàng - giữ tham chiếu đến trạng thái hiện tại
public class Order {
    private OrderState currentState;
    private String orderId;
    private String customerName;
    private double totalAmount;

    public Order(String orderId, String customerName, double totalAmount) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.totalAmount = totalAmount;
        this.currentState = new NewOrderState(); // Trạng thái mặc định: Mới tạo
    }

    // Thay đổi trạng thái
    public void setState(OrderState state) {
        this.currentState = state;
    }

    // Thực thi hành vi theo trạng thái hiện tại
    public void processOrder() {
        currentState.handleOrder(this);
    }

    // Getters
    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public double getTotalAmount() { return totalAmount; }
    public String getCurrentStateName() { return currentState.getStateName(); }
}
