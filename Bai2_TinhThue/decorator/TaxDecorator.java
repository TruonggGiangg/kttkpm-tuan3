package decorator;

// Abstract Decorator: Lớp trừu tượng cho các tax decorator
public abstract class TaxDecorator implements TaxComponent {
    protected TaxComponent wrappedTax;

    public TaxDecorator(TaxComponent taxComponent) {
        this.wrappedTax = taxComponent;
    }

    @Override
    public double calculateTotalTax(double price) {
        return wrappedTax.calculateTotalTax(price);
    }

    @Override
    public String getDescription() {
        return wrappedTax.getDescription();
    }
}
