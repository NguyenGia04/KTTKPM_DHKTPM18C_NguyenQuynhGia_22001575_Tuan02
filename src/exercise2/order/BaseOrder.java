package exercise2.order;

public class BaseOrder implements Order {
    private String description;
    private double cost;

    public BaseOrder(String description, double cost) {
        this.description = description;
        this.cost = cost;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getCost() {
        return cost;
    }
}
