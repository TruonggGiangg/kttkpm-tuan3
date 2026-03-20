package state;

// Concrete State: Trạng thái Hoàn tất
public class CompletedState implements PaymentState {

    @Override
    public void handle(Payment payment) {
        System.out.println("=== TRANG THAI: HOAN TAT ===");
        System.out.println("Giao dich #" + payment.getPaymentId() + " da hoan tat.");
        System.out.println("So tien " + payment.getAmount() + " VND da duoc thanh toan thanh cong.");
        System.out.println("Khong the thuc hien them thao tac tren giao dich nay.");
        System.out.println();
    }

    @Override
    public String getStateName() {
        return "Hoan tat";
    }
}
