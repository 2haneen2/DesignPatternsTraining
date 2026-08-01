package patterns.adapter;

public class PaymentAdapter implements PaymentProcessor {
    private LegacyPayment legacyPayment;
    public PaymentAdapter(LegacyPayment legacyPayment) {
        this.legacyPayment = legacyPayment;
    }
    @Override
    public void pay(double amount) {
        legacyPayment.makePayment(amount);
    }
}
