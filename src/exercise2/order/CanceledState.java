package exercise2.order;

public class CanceledState implements OrderState {
    @Override
    public void handle(OrderContext context) {
        System.out.println("Hủy đơn hàng và hoàn tiền.");
    }

    @Override
    public String getStatus() {
        return "Hủy";
    }
}
