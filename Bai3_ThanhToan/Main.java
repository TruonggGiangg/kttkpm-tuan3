import state.*;
import strategy.*;
import decorator.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================================");
        System.out.println("  BAI 3: HE THONG THANH TOAN");
        System.out.println("  Ap dung: State, Strategy, Decorator Design Patterns");
        System.out.println("========================================================\n");

        // =============================================
        // 1. DEMO STATE PATTERN
        // =============================================
        System.out.println("********************************************************");
        System.out.println("  1. STATE PATTERN - Trang thai giao dich thanh toan");
        System.out.println("********************************************************\n");

        // Giao dịch thành công: Chờ -> Đang xử lý -> Hoàn tất
        Payment payment1 = new Payment("GD001", "Nguyen Van A", 1500000);
        System.out.println("--- Giao dich #GD001: Thanh toan thanh cong ---");
        payment1.process(); // Chờ xử lý -> xác nhận -> Đang xử lý
        payment1.process(); // Đang xử lý -> kết nối cổng -> Hoàn tất
        payment1.process(); // Hoàn tất -> thông báo không thể thao tác thêm

        // Giao dịch thất bại rồi thử lại
        Payment payment2 = new Payment("GD002", "Tran Thi B", 800000);
        System.out.println("--- Giao dich #GD002: That bai roi thu lai ---");
        payment2.process(); // Chờ -> Đang xử lý
        payment2.setState(new FailedState()); // Giả lập lỗi
        payment2.process(); // Thất bại -> quay về Chờ xử lý
        payment2.process(); // Chờ xử lý -> Đang xử lý (thử lại)
        payment2.process(); // Đang xử lý -> Hoàn tất

        // =============================================
        // 2. DEMO STRATEGY PATTERN
        // =============================================
        System.out.println("********************************************************");
        System.out.println("  2. STRATEGY PATTERN - Phuong thuc thanh toan");
        System.out.println("********************************************************\n");

        // Thanh toán bằng thẻ tín dụng
        System.out.println("--- Thanh toan bang the tin dung ---");
        PaymentProcessor processor = new PaymentProcessor(
                new CreditCardPayment("1234567890123456", "NGUYEN VAN A"));
        processor.processPayment(2000000);

        // Đổi sang PayPal
        System.out.println("--- Thanh toan bang PayPal ---");
        processor.setStrategy(new PayPalPayment("nguyenvana@email.com"));
        processor.processPayment(1500000);

        // Đổi sang chuyển khoản ngân hàng
        System.out.println("--- Thanh toan bang chuyen khoan ---");
        processor.setStrategy(new BankTransferPayment("Vietcombank", "0123456789"));
        processor.processPayment(5000000);

        // =============================================
        // 3. DEMO DECORATOR PATTERN
        // =============================================
        System.out.println("********************************************************");
        System.out.println("  3. DECORATOR PATTERN - Tinh nang bo sung thanh toan");
        System.out.println("********************************************************\n");

        double amount = 1000000; // 1,000,000 VND
        System.out.println("So tien goc: " + amount + " VND\n");

        // Thanh toán cơ bản
        PaymentComponent basic = new BasicPayment();
        System.out.println("--- Thanh toan co ban ---");
        System.out.println("Mo ta: " + basic.getDescription());
        System.out.println("Tong tien: " + basic.calculateTotal(amount) + " VND\n");

        // Thanh toán + Phí xử lý (2.5%)
        PaymentComponent withFee = new ProcessingFeeDecorator(new BasicPayment());
        System.out.println("--- Thanh toan + Phi xu ly ---");
        System.out.println("Mo ta: " + withFee.getDescription());
        System.out.println("Tong tien: " + withFee.calculateTotal(amount) + " VND\n");

        // Thanh toán + Giảm giá 10%
        PaymentComponent withDiscount = new DiscountDecorator(new BasicPayment(), 10);
        System.out.println("--- Thanh toan + Giam gia 10% ---");
        System.out.println("Mo ta: " + withDiscount.getDescription());
        System.out.println("Tong tien: " + withDiscount.calculateTotal(amount) + " VND\n");

        // Thanh toán + Giảm giá 10% + Phí xử lý 2.5%
        PaymentComponent discountThenFee = new ProcessingFeeDecorator(
                new DiscountDecorator(new BasicPayment(), 10));
        System.out.println("--- Thanh toan + Giam gia 10% + Phi xu ly 2.5% ---");
        System.out.println("Mo ta: " + discountThenFee.getDescription());
        System.out.println("Tong tien: " + discountThenFee.calculateTotal(amount) + " VND\n");

        // Thanh toán + Giảm giá 10% + Phí xử lý 2.5% + Hoàn tiền 5%
        PaymentComponent fullFeature = new CashbackDecorator(
                new ProcessingFeeDecorator(
                        new DiscountDecorator(new BasicPayment(), 10)));
        System.out.println("--- Thanh toan FULL tinh nang ---");
        System.out.println("Mo ta: " + fullFeature.getDescription());
        System.out.println("Tong tien: " + fullFeature.calculateTotal(amount) + " VND\n");

        // =============================================
        // KẾT LUẬN
        // =============================================
        System.out.println("========================================================");
        System.out.println("  KET LUAN");
        System.out.println("========================================================");
        System.out.println();
        System.out.println("1. STATE PATTERN:");
        System.out.println("   - Quan ly vong doi giao dich: Cho xu ly -> Dang xu ly -> Hoan tat / That bai.");
        System.out.println("   - Moi trang thai co hanh vi rieng (VD: trang thai Hoan tat khong cho thanh toan lai).");
        System.out.println("   - Trang thai That bai cho phep thu lai (quay ve Cho xu ly).");
        System.out.println();
        System.out.println("2. STRATEGY PATTERN:");
        System.out.println("   - Cho phep chon phuong thuc thanh toan tai runtime.");
        System.out.println("   - De dang them phuong thuc moi (VD: MoMo, ZaloPay) ma khong sua code cu.");
        System.out.println("   - Day la pattern PHU HOP NHAT cho viec chon phuong thuc thanh toan.");
        System.out.println();
        System.out.println("3. DECORATOR PATTERN:");
        System.out.println("   - Bo sung tinh nang (phi xu ly, giam gia, hoan tien) ma khong sua BasicPayment.");
        System.out.println("   - Cac decorator chong len nhau linh hoat.");
        System.out.println("   - VD: 1,000,000 -> giam 10% (900,000) -> phi 2.5% (922,500) -> hoan 5% (876,375).");
        System.out.println();
    }
}
