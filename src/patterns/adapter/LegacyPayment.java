package patterns.adapter;

public class LegacyPayment {
    public void makePayment(double amount ){
        System.out.println("Legacy payment: " + amount);
    }
}
