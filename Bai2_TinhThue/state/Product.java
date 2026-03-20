package state;

// Context: Sản phẩm - giữ tham chiếu đến trạng thái thuế hiện tại
public class Product {
    private String name;
    private double price;
    private TaxState currentTaxState;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.currentTaxState = new NormalTaxState(); // Mặc định: thuế bình thường
    }

    // Thay đổi trạng thái thuế
    public void setTaxState(TaxState state) {
        this.currentTaxState = state;
    }

    // Tính thuế theo trạng thái hiện tại
    public double calculateTax() {
        return currentTaxState.calculateTax(price);
    }

    // Hiển thị thông tin
    public void displayInfo() {
        double tax = calculateTax();
        System.out.println("San pham: " + name);
        System.out.println("Gia goc: " + price + " VND");
        System.out.println("Trang thai thue: " + currentTaxState.getStateName());
        System.out.println("Thue: " + tax + " VND");
        System.out.println("Tong tien (sau thue): " + (price + tax) + " VND");
        System.out.println();
    }

    // Getters
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCurrentTaxStateName() { return currentTaxState.getStateName(); }
}
