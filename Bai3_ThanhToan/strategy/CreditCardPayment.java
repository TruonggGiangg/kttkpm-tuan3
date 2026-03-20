package strategy;

// Concrete Strategy: Thanh toán bằng thẻ tín dụng
public class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;
    private String cardHolder;

    public CreditCardPayment(String cardNumber, String cardHolder) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public void pay(double amount) {
        // Ẩn số thẻ, chỉ hiện 4 số cuối
        String maskedCard = "****-****-****-" + cardNumber.substring(cardNumber.length() - 4);
        System.out.println("[The tin dung] Thanh toan " + amount + " VND");
        System.out.println("  -> The so: " + maskedCard);
        System.out.println("  -> Chu the: " + cardHolder);
        System.out.println("  -> Giao dich thanh cong!");
        System.out.println();
    }

    @Override
    public String getMethodName() {
        return "The tin dung";
    }
}
