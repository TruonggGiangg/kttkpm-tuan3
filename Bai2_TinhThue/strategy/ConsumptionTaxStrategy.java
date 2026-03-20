package strategy;

// Concrete Strategy: Thuế tiêu thụ (10%)
public class ConsumptionTaxStrategy implements TaxStrategy {
    private static final double TAX_RATE = 0.10;

    @Override
    public double calculate(double price) {
        return price * TAX_RATE;
    }

    @Override
    public String getDescription() {
        return "Thue tieu thu (10%)";
    }
}
