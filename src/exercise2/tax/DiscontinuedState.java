package exercise2.tax;

public class DiscontinuedState implements ProductState {
    @Override
    public void handle(TaxContext context) {
        System.out.println("Sản phẩm đã ngừng kinh doanh. Không thể tính thuế.");
    }

    @Override
    public String getStatus() {
        return "Ngừng kinh doanh";
    }
}
