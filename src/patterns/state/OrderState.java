package patterns.state;

public interface OrderState {
    void next(Order order);
}