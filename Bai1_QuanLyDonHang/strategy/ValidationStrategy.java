package strategy;

// Concrete Strategy: Kiểm tra thông tin đơn hàng (Mới tạo)
public class ValidationStrategy implements OrderProcessingStrategy {

    @Override
    public void process(String orderId, String customerName, double totalAmount) {
        System.out.println("[Strategy - Kiem tra] Don hang #" + orderId);
        System.out.println("  -> Kiem tra thong tin khach hang: " + customerName);
        System.out.println("  -> Kiem tra tong tien: " + totalAmount + " VND");
        System.out.println("  -> Ket qua: Thong tin hop le!");
        System.out.println();
    }
}
