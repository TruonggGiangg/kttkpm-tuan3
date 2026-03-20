package state;

// Concrete State: Trạng thái Đang xử lý
public class ProcessingState implements OrderState {

    @Override
    public void handleOrder(Order order) {
        System.out.println("=== TRANG THAI: DANG XU LY ===");
        System.out.println("Don hang #" + order.getOrderId() + " dang duoc dong goi...");
        System.out.println("Don hang da duoc ban giao cho don vi van chuyen.");
        System.out.println("Chuyen sang trang thai DA GIAO.");
        System.out.println();

        // Chuyển sang trạng thái tiếp theo
        order.setState(new DeliveredState());
    }

    @Override
    public String getStateName() {
        return "Dang xu ly";
    }
}
