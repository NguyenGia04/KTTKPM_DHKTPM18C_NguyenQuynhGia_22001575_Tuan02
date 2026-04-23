package exercise2.order;

public class ExpressShipping implements ShippingStrategy {
    @Override
    public double calculate(double weight) {
        return weight * 10000 + 20000;
    }
}
