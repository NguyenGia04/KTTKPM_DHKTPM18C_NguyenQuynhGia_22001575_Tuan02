package exercise2.order;

public class StandardShipping implements ShippingStrategy {
    @Override
    public double calculate(double weight) {
        return weight * 5000;
    }
}
