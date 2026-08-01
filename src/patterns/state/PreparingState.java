package patterns.state;

public class PreparingState implements OrderState{
    @Override
    public void next(Order order) {
        System.out.println("Order moved from PreparingState to DeliveredState");
        order.setState(new DeliveredState());
    }
}