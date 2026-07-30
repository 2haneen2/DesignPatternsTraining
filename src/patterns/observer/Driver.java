package patterns.observer;

public class Driver implements Observer {

    @Override
    public void update(String status) {
        System.out.println("Driver: patterns.observer.Order is " + status);
    }
}