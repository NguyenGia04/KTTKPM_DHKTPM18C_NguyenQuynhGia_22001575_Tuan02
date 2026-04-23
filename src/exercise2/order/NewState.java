package exercise2.order;

public class NewState implements OrderState {
    @Override
    public void handle(OrderContext context) {
        System.out.println("Kiểm tra thông tin đơn hàng...");
        context.setState(new ProcessingState());
    }

    @Override
    public String getStatus() {
        return "Mới tạo";
    }
}
