package state;

// Interface State: Định nghĩa các hành vi chung cho tất cả trạng thái đơn hàng
public interface OrderState {
    void handleOrder(Order order);
    String getStateName();
}
