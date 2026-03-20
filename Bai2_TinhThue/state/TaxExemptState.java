package state;

// Concrete State: Trạng thái miễn thuế
public class TaxExemptState implements TaxState {

    @Override
    public double calculateTax(double price) {
        return 0; // Miễn thuế
    }

    @Override
    public String getStateName() {
        return "Mien thue (0%)";
    }
}
