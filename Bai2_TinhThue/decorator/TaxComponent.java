package decorator;

// Component Interface: Định nghĩa interface tính thuế
public interface TaxComponent {
    double calculateTotalTax(double price);
    String getDescription();
}
