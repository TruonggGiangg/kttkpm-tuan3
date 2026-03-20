package decorator;

// Concrete Component: Đơn hàng cơ bản
public class BasicOrder implements OrderComponent {
    private String orderId;
    private double baseCost;

    public BasicOrder(String orderId, double baseCost) {
        this.orderId = orderId;
        this.baseCost = baseCost;
    }

    @Override
    public String getDescription() {
        return "Don hang co ban #" + orderId;
    }

    @Override
    public double getCost() {
        return baseCost;
    }
}
