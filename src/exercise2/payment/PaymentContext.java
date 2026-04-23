package exercise2.payment;

public class PaymentContext {
    private PaymentStrategy strategy;
    private PaymentProcessor processor;
    private TransactionState state;

    public PaymentContext(PaymentStrategy strategy, PaymentProcessor processor) {
        this.strategy = strategy;
        this.processor = processor;
        this.state = new PendingState();
    }

    public void setState(TransactionState state) {
        this.state = state;
    }

    public void processPayment(double amount) {
        System.out.println("--- Khởi tạo giao dịch ---");
        System.out.println("Trạng thái hiện tại: " + state.getStatus());
        
        if (state instanceof SuccessState) {
            System.out.println("Lỗi: Giao dịch này đã thành công trước đó.");
            return;
        }

        double finalAmount = processor.process(amount);
        System.out.println("Số tiền cần thanh toán cuối cùng: " + finalAmount);
        
        strategy.pay(finalAmount);
        state.handle(this);
        
        System.out.println("Trạng thái sau xử lý: " + state.getStatus());
    }
}
