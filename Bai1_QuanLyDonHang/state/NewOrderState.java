package state;

// Concrete State: Trạng thái Mới tạo
public class NewOrderState implements OrderState {

    @Override
    public void handleOrder(Order order) {
        System.out.println("=== TRANG THAI: MOI TAO ===");
        System.out.println("Don hang #" + order.getOrderId() + " - Khach hang: " + order.getCustomerName());
        System.out.println("Dang kiem tra thong tin don hang...");
        System.out.println("Tong tien: " + order.getTotalAmount() + " VND");
        System.out.println("Thong tin hop le. Chuyen sang trang thai DANG XU LY.");
        System.out.println();

        // Chuyển sang trạng thái tiếp theo
        order.setState(new ProcessingState());
    }

    @Override
    public String getStateName() {
        return "Moi tao";
    }
}
