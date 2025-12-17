package adapters;

public interface PaymentGateway {
    void process(double amount);
}
