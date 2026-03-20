package strategy;

// Concrete Strategy: Xác nhận giao hàng (Đã giao)
public class DeliveryConfirmationStrategy implements OrderProcessingStrategy {

    @Override
    public void process(String orderId, String customerName, double totalAmount) {
        System.out.println("[Strategy - Xac nhan giao hang] Don hang #" + orderId);
        System.out.println("  -> Don hang da giao thanh cong den " + customerName + ".");
        System.out.println("  -> Cap nhat trang thai: DA GIAO.");
        System.out.println();
    }
}
