package state;

// Concrete State: Trạng thái Hủy
public class CancelledState implements OrderState {

    @Override
    public void handleOrder(Order order) {
        System.out.println("=== TRANG THAI: HUY ===");
        System.out.println("Don hang #" + order.getOrderId() + " da bi huy.");
        System.out.println("Hoan tien " + order.getTotalAmount() + " VND cho khach hang " + order.getCustomerName() + ".");
        System.out.println();
    }

    @Override
    public String getStateName() {
        return "Da huy";
    }
}
