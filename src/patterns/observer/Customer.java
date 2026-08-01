package patterns.observer;

public class Customer implements Observer {

    @Override
    public void update(String status) {
        System.out.println("Customer: patterns.observer.Order is " + status);
    }
}