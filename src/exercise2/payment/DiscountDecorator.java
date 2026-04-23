package exercise2.payment;

public class DiscountDecorator extends PaymentDecorator {
    private double discountRate;

    public DiscountDecorator(PaymentProcessor processor, double rate) {
        super(processor);
        this.discountRate = rate;
    }

    @Override
    public double process(double amount) {
        double currentAmount = super.process(amount);
        double discount = currentAmount * discountRate;
        System.out.println("- Giảm giá coupon (" + (discountRate * 100) + "%): " + discount);
        return currentAmount - discount;
    }
}
