package strategy;

// Concrete Strategy: Thanh toán bằng chuyển khoản ngân hàng
public class BankTransferPayment implements PaymentStrategy {
    private String bankName;
    private String accountNumber;

    public BankTransferPayment(String bankName, String accountNumber) {
        this.bankName = bankName;
        this.accountNumber = accountNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("[Chuyen khoan ngan hang] Thanh toan " + amount + " VND");
        System.out.println("  -> Ngan hang: " + bankName);
        System.out.println("  -> So tai khoan: " + accountNumber);
        System.out.println("  -> Giao dich thanh cong!");
        System.out.println();
    }

    @Override
    public String getMethodName() {
        return "Chuyen khoan ngan hang";
    }
}
