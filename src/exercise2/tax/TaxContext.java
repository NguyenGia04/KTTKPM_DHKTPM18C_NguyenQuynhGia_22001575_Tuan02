package exercise2.tax;

public class TaxContext {
    private Product product;
    private TaxStrategy taxStrategy;
    private ProductState state;

    public TaxContext(Product product, TaxStrategy strategy) {
        this.product = product;
        this.taxStrategy = strategy;
        this.state = new ActiveState();
    }

    public void setState(ProductState state) {
        this.state = state;
    }

    public void displayInfo() {
        System.out.println("------------------------------------");
        System.out.println("Sản phẩm: " + product.getName());
        System.out.println("Trạng thái: " + state.getStatus());
        
        if (state instanceof DiscontinuedState) {
            System.out.println("Thông báo: Không thể tính toán cho sản phẩm ngừng kinh doanh.");
            return;
        }

        double price = product.getPrice();
        double tax = taxStrategy.calculateTax(price);
        System.out.println("Giá cơ bản (gồm phí nếu có): " + price);
        System.out.println("Thuế áp dụng: " + tax);
        System.out.println("Tổng cộng: " + (price + tax));
    }
}
