package exercise2.payment;

public class BasePaymentProcessor implements PaymentProcessor {
    @Override
    public double process(double amount) {
        return amount;
    }
}
