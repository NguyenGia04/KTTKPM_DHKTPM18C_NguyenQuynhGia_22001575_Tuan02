package exercise2.order;

public interface OrderState {
    void handle(OrderContext context);
    String getStatus();
}
