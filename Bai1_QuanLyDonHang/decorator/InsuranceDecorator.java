package decorator;

// Concrete Decorator: Bảo hiểm đơn hàng
public class InsuranceDecorator extends OrderDecorator {
    private static final double INSURANCE_COST = 50000; // 50,000 VND

    public InsuranceDecorator(OrderComponent order) {
        super(order);
    }

    @Override
    public String getDescription() {
        return wrappedOrder.getDescription() + " + Bao hiem don hang";
    }

    @Override
    public double getCost() {
        return wrappedOrder.getCost() + INSURANCE_COST;
    }
}
