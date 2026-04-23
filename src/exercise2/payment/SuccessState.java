package exercise2.payment;

public class SuccessState implements TransactionState {
    @Override
    public void handle(PaymentContext context) {
        System.out.println("Giao dịch đã hoàn tất thành công.");
    }

    @Override
    public String getStatus() {
        return "Thành công (Success)";
    }
}
