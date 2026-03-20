package state;

// Concrete State: Trạng thái thuế bình thường (thuế tiêu thụ 10%)
public class NormalTaxState implements TaxState {
    private static final double TAX_RATE = 0.10; // 10%

    @Override
    public double calculateTax(double price) {
        return price * TAX_RATE;
    }

    @Override
    public String getStateName() {
        return "Thue binh thuong (10%)";
    }
}
