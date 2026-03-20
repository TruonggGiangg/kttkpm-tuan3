package decorator;

// Concrete Decorator: Giao hàng nhanh
public class ExpressShippingDecorator extends OrderDecorator {
    private static final double EXPRESS_SHIPPING_COST = 35000; // 35,000 VND

    public ExpressShippingDecorator(OrderComponent order) {
        super(order);
    }

    @Override
    public String getDescription() {
        return wrappedOrder.getDescription() + " + Giao hang nhanh";
    }

    @Override
    public double getCost() {
        return wrappedOrder.getCost() + EXPRESS_SHIPPING_COST;
    }
}
