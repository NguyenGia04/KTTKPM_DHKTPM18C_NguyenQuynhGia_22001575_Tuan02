package exercise2.order;

public class GiftWrapDecorator extends OrderDecorator {
    public GiftWrapDecorator(Order order) {
        super(order);
    }

    @Override
    public String getDescription() {
        return decoratedOrder.getDescription() + " + Gói quà";
    }

    @Override
    public double getCost() {
        return decoratedOrder.getCost() + 10000;
    }
}
