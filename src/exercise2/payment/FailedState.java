package exercise2.payment;

public class FailedState implements TransactionState {
    @Override
    public void handle(PaymentContext context) {
        System.out.println("Giao dịch thất bại. Vui lòng kiểm tra lại số dư.");
    }

    @Override
    public String getStatus() {
        return "Thất bại (Failed)";
    }
}
