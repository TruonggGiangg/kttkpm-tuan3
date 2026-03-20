package state;

// Concrete State: Trạng thái thuế xa xỉ (20%)
public class LuxuryTaxState implements TaxState {
    private static final double TAX_RATE = 0.20; // 20%

    @Override
    public double calculateTax(double price) {
        return price * TAX_RATE;
    }

    @Override
    public String getStateName() {
        return "Thue xa xi (20%)";
    }
}
