package exercise2.tax;

public class TaxDemo {
    public static void main(String[] args) {
        // Tạo sản phẩm xa xỉ nhập khẩu
        Product car = new BaseProduct("Oto Mercedes", 2000000000.0);
        car = new ImportSurchargeDecorator(car);

        // Chiến lược thuế đặc biệt
        TaxContext context = new TaxContext(car, new LuxuryTaxStrategy());
        context.displayInfo();

        // Thay đổi sang sản phẩm thông thường
        Product bread = new BaseProduct("Bánh mì", 20000.0);
        TaxContext context2 = new TaxContext(bread, new ConsumptionTaxStrategy());
        context2.displayInfo();

        // Thử nghiệm trạng thái ngừng kinh doanh
        context2.setState(new DiscontinuedState());
        context2.displayInfo();
    }
}
