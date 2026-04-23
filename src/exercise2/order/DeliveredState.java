package exercise2.order;

public class DeliveredState implements OrderState {
    @Override
    public void handle(OrderContext context) {
        System.out.println("Cập nhật trạng thái: Đã giao thành công.");
    }

    @Override
    public String getStatus() {
        return "Đã giao";
    }
}
