package exercise2.payment;

public abstract class PaymentDecorator implements PaymentProcessor {
    protected PaymentProcessor decoratedProcessor;

    public PaymentDecorator(PaymentProcessor processor) {
        this.decoratedProcessor = processor;
    }

    @Override
    public double process(double amount) {
        return decoratedProcessor.process(amount);
    }
}
