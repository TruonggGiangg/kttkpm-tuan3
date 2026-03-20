package decorator;

// Concrete Decorator: Thuế tiêu thụ (10%)
public class ConsumptionTaxDecorator extends TaxDecorator {
    private static final double TAX_RATE = 0.10;

    public ConsumptionTaxDecorator(TaxComponent taxComponent) {
        super(taxComponent);
    }

    @Override
    public double calculateTotalTax(double price) {
        return wrappedTax.calculateTotalTax(price) + (price * TAX_RATE);
    }

    @Override
    public String getDescription() {
        return wrappedTax.getDescription() + " + Thue tieu thu (10%)";
    }
}
