package exercise2.payment;

public class PaymentDemo {
    public static void main(String[] args) {
        // Thanh toán qua Credit Card với phí xử lý và giảm giá
        PaymentProcessor processor = new BasePaymentProcessor();
        processor = new ProcessingFeeDecorator(processor); // + 5000
        processor = new DiscountDecorator(processor, 0.1); // - 10%
        
        PaymentContext context = new PaymentContext(new CreditCardStrategy(), processor);
        context.processPayment(100000); // 100k

        System.out.println("\n------------------------------------\n");

        // Thanh toán qua PayPal chỉ có giảm giá
        PaymentProcessor processor2 = new BasePaymentProcessor();
        processor2 = new DiscountDecorator(processor2, 0.2); // - 20%
        
        PaymentContext context2 = new PaymentContext(new PayPalStrategy(), processor2);
        context2.processPayment(500000);
    }
}
