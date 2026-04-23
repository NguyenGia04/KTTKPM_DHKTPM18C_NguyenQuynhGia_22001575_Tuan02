package exercise2.tax;

public class ImportSurchargeDecorator extends ProductDecorator {
    public ImportSurchargeDecorator(Product product) {
        super(product);
    }

    @Override
    public String getName() {
        return decoratedProduct.getName() + " (Nhập khẩu)";
    }

    @Override
    public double getPrice() {
        return decoratedProduct.getPrice() + 200000; // Phí nhập khẩu cố định
    }
}
