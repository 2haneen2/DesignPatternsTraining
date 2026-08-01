package patterns.state;

public class StateDemo {

    public static void main(String[] args) {

        Order order = new Order();

        order.setState(new NewState());

        order.next();
        order.next();
        order.next();
    }
}