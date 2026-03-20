package strategy;

// Strategy Interface: Chiến lược tính thuế
public interface TaxStrategy {
    double calculate(double price);
    String getDescription();
}
