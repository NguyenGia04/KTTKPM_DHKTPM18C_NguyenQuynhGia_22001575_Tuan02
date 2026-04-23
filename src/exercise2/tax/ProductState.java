package exercise2.tax;

public interface ProductState {
    void handle(TaxContext context);
    String getStatus();
}
