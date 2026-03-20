package decorator;

// Concrete Decorator: Bọc quà tặng
public class GiftWrapDecorator extends OrderDecorator {
    private static final double GIFT_WRAP_COST = 25000; // 25,000 VND

    public GiftWrapDecorator(OrderComponent order) {
        super(order);
    }

    @Override
    public String getDescription() {
        return wrappedOrder.getDescription() + " + Boc qua tang";
    }

    @Override
    public double getCost() {
        return wrappedOrder.getCost() + GIFT_WRAP_COST;
    }
}
