package state;

// Concrete State: Trạng thái Đã giao
public class DeliveredState implements OrderState {

    @Override
    public void handleOrder(Order order) {
        System.out.println("=== TRANG THAI: DA GIAO ===");
        System.out.println("Don hang #" + order.getOrderId() + " da giao thanh cong den khach hang " + order.getCustomerName() + ".");
        System.out.println("Cap nhat trang thai don hang: DA GIAO.");
        System.out.println();
    }

    @Override
    public String getStateName() {
        return "Da giao";
    }
}
