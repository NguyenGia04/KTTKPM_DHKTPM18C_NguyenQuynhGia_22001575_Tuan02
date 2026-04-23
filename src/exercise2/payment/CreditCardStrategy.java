package exercise2.payment;

public class CreditCardStrategy implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán " + amount + " qua Thẻ tín dụng.");
    }
}
