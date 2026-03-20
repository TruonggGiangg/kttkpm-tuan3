import state.*;
import strategy.*;
import decorator.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================================");
        System.out.println("  BAI 1: HE THONG QUAN LY DON HANG");
        System.out.println("  Ap dung: State, Strategy, Decorator Design Patterns");
        System.out.println("========================================================\n");

        // =============================================
        // 1. DEMO STATE PATTERN
        // =============================================
        System.out.println("********************************************************");
        System.out.println("  1. STATE PATTERN - Quan ly trang thai don hang");
        System.out.println("********************************************************\n");

        // Tạo đơn hàng mới
        Order order1 = new Order("DH001", "Nguyen Van A", 500000);

        // Xử lý qua từng trạng thái: Mới tạo -> Đang xử lý -> Đã giao
        System.out.println("--- Don hang #DH001: Quy trinh binh thuong ---");
        order1.processOrder(); // Mới tạo -> Kiểm tra -> chuyển Đang xử lý
        order1.processOrder(); // Đang xử lý -> Đóng gói & Vận chuyển -> chuyển Đã giao
        order1.processOrder(); // Đã giao -> Xác nhận giao hàng

        // Tạo đơn hàng bị hủy
        Order order2 = new Order("DH002", "Tran Thi B", 300000);
        System.out.println("--- Don hang #DH002: Don hang bi huy ---");
        order2.processOrder(); // Mới tạo -> Kiểm tra
        order2.setState(new CancelledState()); // Hủy đơn hàng
        order2.processOrder(); // Hủy -> Hoàn tiền

        // =============================================
        // 2. DEMO STRATEGY PATTERN
        // =============================================
        System.out.println("********************************************************");
        System.out.println("  2. STRATEGY PATTERN - Chien luoc xu ly don hang");
        System.out.println("********************************************************\n");

        OrderProcessor processor = new OrderProcessor(new ValidationStrategy());

        System.out.println("--- Buoc 1: Kiem tra don hang ---");
        processor.executeStrategy("DH003", "Le Van C", 750000);

        System.out.println("--- Buoc 2: Dong goi & Van chuyen ---");
        processor.setStrategy(new PackagingAndShippingStrategy());
        processor.executeStrategy("DH003", "Le Van C", 750000);

        System.out.println("--- Buoc 3: Xac nhan giao hang ---");
        processor.setStrategy(new DeliveryConfirmationStrategy());
        processor.executeStrategy("DH003", "Le Van C", 750000);

        System.out.println("--- Truong hop huy don hang ---");
        processor.setStrategy(new CancellationAndRefundStrategy());
        processor.executeStrategy("DH004", "Pham Thi D", 200000);

        // =============================================
        // 3. DEMO DECORATOR PATTERN
        // =============================================
        System.out.println("********************************************************");
        System.out.println("  3. DECORATOR PATTERN - Bo sung tinh nang don hang");
        System.out.println("********************************************************\n");

        // Đơn hàng cơ bản
        OrderComponent basicOrder = new BasicOrder("DH005", 500000);
        System.out.println("--- Don hang co ban ---");
        System.out.println("Mo ta: " + basicOrder.getDescription());
        System.out.println("Chi phi: " + basicOrder.getCost() + " VND\n");

        // Đơn hàng + Bọc quà
        OrderComponent giftOrder = new GiftWrapDecorator(new BasicOrder("DH005", 500000));
        System.out.println("--- Don hang + Boc qua ---");
        System.out.println("Mo ta: " + giftOrder.getDescription());
        System.out.println("Chi phi: " + giftOrder.getCost() + " VND\n");

        // Đơn hàng + Bọc quà + Bảo hiểm
        OrderComponent insuredGiftOrder = new InsuranceDecorator(
                new GiftWrapDecorator(new BasicOrder("DH005", 500000)));
        System.out.println("--- Don hang + Boc qua + Bao hiem ---");
        System.out.println("Mo ta: " + insuredGiftOrder.getDescription());
        System.out.println("Chi phi: " + insuredGiftOrder.getCost() + " VND\n");

        // Đơn hàng + Bọc quà + Bảo hiểm + Giao hàng nhanh
        OrderComponent fullServiceOrder = new ExpressShippingDecorator(
                new InsuranceDecorator(
                        new GiftWrapDecorator(new BasicOrder("DH005", 500000))));
        System.out.println("--- Don hang FULL dich vu ---");
        System.out.println("Mo ta: " + fullServiceOrder.getDescription());
        System.out.println("Chi phi: " + fullServiceOrder.getCost() + " VND\n");

        // =============================================
        // KẾT LUẬN
        // =============================================
        System.out.println("========================================================");
        System.out.println("  KET LUAN");
        System.out.println("========================================================");
        System.out.println();
        System.out.println("1. STATE PATTERN:");
        System.out.println("   - Tach biet cac trang thai don hang thanh cac lop rieng.");
        System.out.println("   - Moi trang thai tu dong chuyen sang trang thai tiep theo.");
        System.out.println("   - Tranh su dung if-else phuc tap de kiem tra trang thai.");
        System.out.println();
        System.out.println("2. STRATEGY PATTERN:");
        System.out.println("   - Tach biet cac thuat toan xu ly thanh cac strategy rieng.");
        System.out.println("   - Co the thay doi strategy tai runtime mot cach linh hoat.");
        System.out.println("   - De dang them strategy moi ma khong sua code cu.");
        System.out.println();
        System.out.println("3. DECORATOR PATTERN:");
        System.out.println("   - Bo sung tinh nang (boc qua, bao hiem, giao nhanh)");
        System.out.println("     ma khong sua lop BasicOrder.");
        System.out.println("   - Cac decorator co the chong len nhau linh hoat.");
        System.out.println("   - Tinh tong chi phi tu dong cong don qua cac lop decorator.");
        System.out.println();
    }
}
