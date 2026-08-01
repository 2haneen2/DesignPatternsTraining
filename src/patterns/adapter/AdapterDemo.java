package patterns.adapter;

public class AdapterDemo {
    public static void main(String[] args) {

        LegacyPayment legacyPayment = new LegacyPayment();

        PaymentProcessor paymentProcessor = new PaymentAdapter(legacyPayment);

        paymentProcessor.pay(100);
    }
}
