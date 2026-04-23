package exercise2.payment;

public class ProcessingFeeDecorator extends PaymentDecorator {
    public ProcessingFeeDecorator(PaymentProcessor processor) {
        super(processor);
    }

    @Override
    public double process(double amount) {
        double currentAmount = super.process(amount);
        System.out.println("+ Cộng phí xử lý: 5000");
        return currentAmount + 5000;
    }
}
