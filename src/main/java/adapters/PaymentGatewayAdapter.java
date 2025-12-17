package adapters;

public class PaymentGatewayAdapter implements PaymentGateway {

    private LegacyPaymentSystem legacySystem;

    public PaymentGatewayAdapter(LegacyPaymentSystem legacySystem) {
        this.legacySystem = legacySystem;
    }

    @Override
    public void process(double amount) {
        legacySystem.sendPayment(amount);
    }
}
