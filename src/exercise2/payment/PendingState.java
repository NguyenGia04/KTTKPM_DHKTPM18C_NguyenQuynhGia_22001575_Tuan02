package exercise2.payment;

public class PendingState implements TransactionState {
    @Override
    public void handle(PaymentContext context) {
        System.out.println("Giao dịch đang chờ xử lý...");
        // Giả sử xử lý thành công
        context.setState(new SuccessState());
    }

    @Override
    public String getStatus() {
        return "Đang chờ (Pending)";
    }
}
