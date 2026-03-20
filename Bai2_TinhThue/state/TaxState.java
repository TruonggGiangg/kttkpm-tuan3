package state;

// Interface State: Định nghĩa trạng thái thuế của sản phẩm
public interface TaxState {
    double calculateTax(double price);
    String getStateName();
}
