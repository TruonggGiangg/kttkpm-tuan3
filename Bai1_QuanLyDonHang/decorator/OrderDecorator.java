package decorator;

// Abstract Decorator: Lớp trừu tượng cho các decorator
public abstract class OrderDecorator implements OrderComponent {
    protected OrderComponent wrappedOrder;

    public OrderDecorator(OrderComponent order) {
        this.wrappedOrder = order;
    }

    @Override
    public String getDescription() {
        return wrappedOrder.getDescription();
    }

    @Override
    public double getCost() {
        return wrappedOrder.getCost();
    }
}
