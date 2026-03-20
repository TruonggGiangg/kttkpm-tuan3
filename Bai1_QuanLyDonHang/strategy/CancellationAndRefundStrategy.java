package strategy;

// Concrete Strategy: Hủy đơn hàng và hoàn tiền (Hủy)
public class CancellationAndRefundStrategy implements OrderProcessingStrategy {

    @Override
    public void process(String orderId, String customerName, double totalAmount) {
        System.out.println("[Strategy - Huy & Hoan tien] Don hang #" + orderId);
        System.out.println("  -> Huy don hang.");
        System.out.println("  -> Hoan tien " + totalAmount + " VND cho khach hang " + customerName + ".");
        System.out.println();
    }
}
