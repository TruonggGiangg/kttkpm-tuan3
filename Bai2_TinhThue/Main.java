import state.*;
import strategy.*;
import decorator.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================================");
        System.out.println("  BAI 2: TINH TOAN THUE CHO SAN PHAM");
        System.out.println("  Ap dung: State, Strategy, Decorator Design Patterns");
        System.out.println("========================================================\n");

        // =============================================
        // 1. DEMO STATE PATTERN
        // =============================================
        System.out.println("********************************************************");
        System.out.println("  1. STATE PATTERN - Trang thai thue cua san pham");
        System.out.println("********************************************************\n");

        // Sản phẩm bình thường
        Product product1 = new Product("Ao thun", 200000);
        System.out.println("--- San pham binh thuong ---");
        product1.displayInfo();

        // Chuyển sang trạng thái thuế xa xỉ
        Product product2 = new Product("Tui xach hang hieu", 5000000);
        product2.setTaxState(new LuxuryTaxState());
        System.out.println("--- San pham xa xi ---");
        product2.displayInfo();

        // Chuyển sang trạng thái miễn thuế
        Product product3 = new Product("Sach giao khoa", 50000);
        product3.setTaxState(new TaxExemptState());
        System.out.println("--- San pham mien thue ---");
        product3.displayInfo();

        // Thay đổi trạng thái thuế tại runtime
        System.out.println("--- Thay doi trang thai thue tai runtime ---");
        System.out.println("San pham 'Ao thun' chuyen tu thue binh thuong sang mien thue:");
        product1.setTaxState(new TaxExemptState());
        product1.displayInfo();

        // =============================================
        // 2. DEMO STRATEGY PATTERN
        // =============================================
        System.out.println("********************************************************");
        System.out.println("  2. STRATEGY PATTERN - Chien luoc tinh thue");
        System.out.println("********************************************************\n");

        TaxCalculator calculator = new TaxCalculator(new ConsumptionTaxStrategy());

        // Tính thuế tiêu thụ
        System.out.println("--- Ap dung thue tieu thu ---");
        calculator.calculateAndDisplay("Dien thoai", 10000000);

        // Đổi sang strategy VAT
        System.out.println("--- Ap dung thue VAT ---");
        calculator.setStrategy(new VATStrategy());
        calculator.calculateAndDisplay("May tinh xach tay", 20000000);

        // Đổi sang strategy thuế xa xỉ
        System.out.println("--- Ap dung thue xa xi ---");
        calculator.setStrategy(new LuxuryTaxStrategy());
        calculator.calculateAndDisplay("Dong ho Rolex", 150000000);

        // =============================================
        // 3. DEMO DECORATOR PATTERN
        // =============================================
        System.out.println("********************************************************");
        System.out.println("  3. DECORATOR PATTERN - Chong nhieu loai thue");
        System.out.println("********************************************************\n");

        double price = 1000000; // 1,000,000 VND
        System.out.println("Gia san pham goc: " + price + " VND\n");

        // Chỉ thuế cơ bản (0%)
        TaxComponent baseTax = new BaseTax();
        System.out.println("--- Chi thue co ban ---");
        System.out.println("Mo ta: " + baseTax.getDescription());
        System.out.println("Tong thue: " + baseTax.calculateTotalTax(price) + " VND");
        System.out.println("Tong tien: " + (price + baseTax.calculateTotalTax(price)) + " VND\n");

        // Thuế tiêu thụ (10%)
        TaxComponent consumptionTax = new ConsumptionTaxDecorator(new BaseTax());
        System.out.println("--- Them thue tieu thu ---");
        System.out.println("Mo ta: " + consumptionTax.getDescription());
        System.out.println("Tong thue: " + consumptionTax.calculateTotalTax(price) + " VND");
        System.out.println("Tong tien: " + (price + consumptionTax.calculateTotalTax(price)) + " VND\n");

        // Thuế tiêu thụ + VAT (10% + 8% = 18%)
        TaxComponent consumptionAndVAT = new VATDecorator(
                new ConsumptionTaxDecorator(new BaseTax()));
        System.out.println("--- Them thue tieu thu + VAT ---");
        System.out.println("Mo ta: " + consumptionAndVAT.getDescription());
        System.out.println("Tong thue: " + consumptionAndVAT.calculateTotalTax(price) + " VND");
        System.out.println("Tong tien: " + (price + consumptionAndVAT.calculateTotalTax(price)) + " VND\n");

        // Thuế tiêu thụ + VAT + Thuế xa xỉ (10% + 8% + 20% = 38%)
        TaxComponent fullTax = new LuxuryTaxDecorator(
                new VATDecorator(
                        new ConsumptionTaxDecorator(new BaseTax())));
        System.out.println("--- Them thue tieu thu + VAT + Thue xa xi ---");
        System.out.println("Mo ta: " + fullTax.getDescription());
        System.out.println("Tong thue: " + fullTax.calculateTotalTax(price) + " VND");
        System.out.println("Tong tien: " + (price + fullTax.calculateTotalTax(price)) + " VND\n");

        // =============================================
        // KẾT LUẬN
        // =============================================
        System.out.println("========================================================");
        System.out.println("  KET LUAN");
        System.out.println("========================================================");
        System.out.println();
        System.out.println("1. STATE PATTERN:");
        System.out.println("   - Quan ly trang thai thue cua san pham (binh thuong, xa xi, mien thue).");
        System.out.println("   - Khi trang thai thay doi, cach tinh thue tu dong thay doi theo.");
        System.out.println("   - San pham co the chuyen doi trang thai thue tai runtime.");
        System.out.println();
        System.out.println("2. STRATEGY PATTERN:");
        System.out.println("   - Cho phep chon 1 trong nhieu chien luoc tinh thue tai runtime.");
        System.out.println("   - De dang them loai thue moi (VD: thue moi truong) ma khong sua code cu.");
        System.out.println("   - Tach biet thuat toan tinh thue ra khoi logic kinh doanh.");
        System.out.println();
        System.out.println("3. DECORATOR PATTERN:");
        System.out.println("   - Cho phep CHONG nhieu loai thue len nhau linh hoat.");
        System.out.println("   - VD: San pham xa xi chiu ca thue tieu thu (10%) + VAT (8%) + thue xa xi (20%) = 38%.");
        System.out.println("   - Khong can sua class BaseTax khi them loai thue moi.");
        System.out.println("   - Day la pattern PHU HOP NHAT cho bai toan nay.");
        System.out.println();
    }
}
