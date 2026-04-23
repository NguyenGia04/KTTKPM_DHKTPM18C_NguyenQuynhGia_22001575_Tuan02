package exercise2.payment;

public interface TransactionState {
    void handle(PaymentContext context);
    String getStatus();
}
