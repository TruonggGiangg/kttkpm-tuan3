package decorator;

// Concrete Decorator: Thuế xa xỉ (20%)
public class LuxuryTaxDecorator extends TaxDecorator {
    private static final double TAX_RATE = 0.20;

    public LuxuryTaxDecorator(TaxComponent taxComponent) {
        super(taxComponent);
    }

    @Override
    public double calculateTotalTax(double price) {
        return wrappedTax.calculateTotalTax(price) + (price * TAX_RATE);
    }

    @Override
    public String getDescription() {
        return wrappedTax.getDescription() + " + Thue xa xi (20%)";
    }
}
