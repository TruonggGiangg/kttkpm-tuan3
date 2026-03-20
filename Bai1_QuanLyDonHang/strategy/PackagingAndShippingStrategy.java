package strategy;

// Concrete Strategy: Đóng gói và vận chuyển (Đang xử lý)
public class PackagingAndShippingStrategy implements OrderProcessingStrategy {

    @Override
    public void process(String orderId, String customerName, double totalAmount) {
        System.out.println("[Strategy - Dong goi & Van chuyen] Don hang #" + orderId);
        System.out.println("  -> Dang dong goi san pham...");
        System.out.println("  -> Ban giao cho don vi van chuyen.");
        System.out.println("  -> Don hang dang tren duong giao den " + customerName + ".");
        System.out.println();
    }
}
