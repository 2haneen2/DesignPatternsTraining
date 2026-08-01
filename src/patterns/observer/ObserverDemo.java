package patterns.observer;

public class ObserverDemo {
    public static void main(String[] args) {
        Customer customer = new Customer();
        Driver driver = new Driver();
        Order order = new Order();


        order.addObserver(customer);
        order.addObserver(driver);
        order.setStatus("Ready");
    }
}
