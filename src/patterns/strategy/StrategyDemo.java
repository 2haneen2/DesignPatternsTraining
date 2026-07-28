package patterns.strategy;

public class StrategyDemo {

    public static void main(String[] args) {

        PaymentService service = new PaymentService();

        service.setPaymentStrategy(new CashPayment());
        service.processPayment(50);

        service.setPaymentStrategy(new CreditCardPayment());
        service.processPayment(100);
    }
}
