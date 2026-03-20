package decorator;

// Concrete Decorator: Thuế VAT (8%)
public class VATDecorator extends TaxDecorator {
    private static final double TAX_RATE = 0.08;

    public VATDecorator(TaxComponent taxComponent) {
        super(taxComponent);
    }

    @Override
    public double calculateTotalTax(double price) {
        return wrappedTax.calculateTotalTax(price) + (price * TAX_RATE);
    }

    @Override
    public String getDescription() {
        return wrappedTax.getDescription() + " + Thue VAT (8%)";
    }
}
