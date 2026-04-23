package exercise2.order;

public class InsuranceDecorator extends OrderDecorator {
    public InsuranceDecorator(Order order) {
        super(order);
    }

    @Override
    public String getDescription() {
        return decoratedOrder.getDescription() + " + Bảo hiểm";
    }

    @Override
    public double getCost() {
        return decoratedOrder.getCost() + 50000;
    }
}
