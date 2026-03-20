package strategy;

// Concrete Strategy: Thuế đặc biệt cho sản phẩm xa xỉ (20%)
public class LuxuryTaxStrategy implements TaxStrategy {
    private static final double TAX_RATE = 0.20;

    @Override
    public double calculate(double price) {
        return price * TAX_RATE;
    }

    @Override
    public String getDescription() {
        return "Thue xa xi (20%)";
    }
}
