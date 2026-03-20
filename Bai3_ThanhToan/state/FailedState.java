package state;

// Concrete State: Trạng thái Thất bại
public class FailedState implements PaymentState {

    @Override
    public void handle(Payment payment) {
        System.out.println("=== TRANG THAI: THAT BAI ===");
        System.out.println("Giao dich #" + payment.getPaymentId() + " that bai!");
        System.out.println("Khong the xu ly thanh toan " + payment.getAmount() + " VND.");
        System.out.println("Vui long thu lai. Chuyen ve trang thai CHO XU LY.");
        System.out.println();

        // Cho phép thử lại -> quay về Pending
        payment.setState(new PendingState());
    }

    @Override
    public String getStateName() {
        return "That bai";
    }
}
