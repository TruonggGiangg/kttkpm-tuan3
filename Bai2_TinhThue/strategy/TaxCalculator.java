package strategy;

// Context cho Strategy Pattern: Bộ tính thuế
public class TaxCalculator {
    private TaxStrategy strategy;

    public TaxCalculator(TaxStrategy strategy) {
        this.strategy = strategy;
    }

    // Thay đổi strategy tại runtime
    public void setStrategy(TaxStrategy strategy) {
        this.strategy = strategy;
    }

    // Tính thuế theo strategy hiện tại
    public void calculateAndDisplay(String productName, double price) {
        double tax = strategy.calculate(price);
        System.out.println("San pham: " + productName);
        System.out.println("Gia goc: " + price + " VND");
        System.out.println("Loai thue: " + strategy.getDescription());
        System.out.println("Tien thue: " + tax + " VND");
        System.out.println("Tong tien: " + (price + tax) + " VND");
        System.out.println();
    }
}
