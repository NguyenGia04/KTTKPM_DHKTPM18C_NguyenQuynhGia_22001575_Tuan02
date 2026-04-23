package exercise2.tax;

public class ActiveState implements ProductState {
    @Override
    public void handle(TaxContext context) {
        System.out.println("Sản phẩm đang kinh doanh bình thường.");
    }

    @Override
    public String getStatus() {
        return "Đang kinh doanh";
    }
}
