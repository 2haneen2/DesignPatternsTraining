package patterns.state;

public class NewState implements OrderState {

    @Override
    public void next(Order order) {
    order.setState(new PreparingState());
    }
}