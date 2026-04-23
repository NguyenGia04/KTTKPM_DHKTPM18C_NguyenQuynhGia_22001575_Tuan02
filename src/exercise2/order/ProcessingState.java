package exercise2.order;

public class ProcessingState implements OrderState {
    @Override
    public void handle(OrderContext context) {
        System.out.println("Đang đóng gói và vận chuyển...");
        context.setState(new DeliveredState());
    }

    @Override
    public String getStatus() {
        return "Đang xử lý";
    }
}
