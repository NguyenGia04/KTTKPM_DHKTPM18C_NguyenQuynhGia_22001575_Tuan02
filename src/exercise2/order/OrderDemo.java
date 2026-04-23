package exercise2.order;

public class OrderDemo {
    public static void main(String[] args) {
        // Tạo đơn hàng cơ bản
        Order myOrder = new BaseOrder("Laptop Dell", 15000000);
        
        // Dùng Decorator thêm tính năng
        myOrder = new GiftWrapDecorator(myOrder);
        myOrder = new InsuranceDecorator(myOrder);

        // Tạo context với State Pattern
        OrderContext context = new OrderContext(myOrder);
        
        // Dùng Strategy Pattern cho giao hàng
        context.setShippingStrategy(new ExpressShipping());

        context.displayInfo();
        
        // Chuyển trạng thái
        context.process(); // Sang Processing
        context.displayInfo();
        
        context.process(); // Sang Delivered
        context.displayInfo();
    }
}
