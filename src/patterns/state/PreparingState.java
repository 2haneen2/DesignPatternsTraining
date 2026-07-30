package patterns.state;

public class PreparingState implements OrderState{
    @Override
    public void next(Order order) {
        order.setState(new DeliveredState());
    }
}
