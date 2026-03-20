package decorator;

// Concrete Component: Thuế cơ bản (0%)
public class BaseTax implements TaxComponent {

    @Override
    public double calculateTotalTax(double price) {
        return 0; // Thuế cơ bản = 0
    }

    @Override
    public String getDescription() {
        return "Thue co ban (0%)";
    }
}
