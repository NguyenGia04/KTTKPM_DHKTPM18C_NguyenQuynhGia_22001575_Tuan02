package exercise2.order;

public class OrderContext {
    private OrderState state;
    private Order order;
    private ShippingStrategy shippingStrategy;

    public OrderContext(Order order) {
        this.order = order;
        this.state = new NewState(); // Mặc định là Mới tạo
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void setShippingStrategy(ShippingStrategy strategy) {
        this.shippingStrategy = strategy;
    }

    public void process() {
        state.handle(this);
    }

    public String getStatus() {
        return state.getStatus();
    }

    public void displayInfo() {
        System.out.println("------------------------------------");
        System.out.println("Sản phẩm: " + order.getDescription());
        System.out.println("Trạng thái: " + getStatus());
        double totalCost = order.getCost();
        if (shippingStrategy != null) {
            totalCost += shippingStrategy.calculate(2.0); // Giả sử trọng lượng 2kg
        }
        System.out.println("Tổng chi phí: " + totalCost);
    }
}
