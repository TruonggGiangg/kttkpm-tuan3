package state;

// Concrete State: Trạng thái Đang xử lý
public class ProcessingState implements PaymentState {

    @Override
    public void handle(Payment payment) {
        System.out.println("=== TRANG THAI: DANG XU LY ===");
        System.out.println("Giao dich #" + payment.getPaymentId() + " dang duoc xu ly...");
        System.out.println("Ket noi cong thanh toan...");
        System.out.println("Giao dich thanh cong! Chuyen sang trang thai HOAN TAT.");
        System.out.println();

        // Chuyển sang trạng thái tiếp theo
        payment.setState(new CompletedState());
    }

    @Override
    public String getStateName() {
        return "Dang xu ly";
    }
}
