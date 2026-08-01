package patterns.state;

public class NewState implements OrderState {

    @Override
    public void next(Order order) {
    System.out.println("Order moved from NewState to PreparingState");
    order.setState(new PreparingState());

    }
}