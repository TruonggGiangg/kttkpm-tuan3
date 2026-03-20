package state;

// Concrete State: Trạng thái Chờ xử lý
public class PendingState implements PaymentState {

    @Override
    public void handle(Payment payment) {
        System.out.println("=== TRANG THAI: CHO XU LY ===");
        System.out.println("Giao dich #" + payment.getPaymentId() + " - Khach hang: " + payment.getCustomerName());
        System.out.println("So tien: " + payment.getAmount() + " VND");
        System.out.println("Dang cho xac nhan tu khach hang...");
        System.out.println("Khach hang da xac nhan. Chuyen sang trang thai DANG XU LY.");
        System.out.println();

        // Chuyển sang trạng thái tiếp theo
        payment.setState(new ProcessingState());
    }

    @Override
    public String getStateName() {
        return "Cho xu ly";
    }
}
