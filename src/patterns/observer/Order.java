package patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<Observer> observers = new ArrayList<>();
    private String status;

    public void addObserver(Observer observer){
        observers.add(observer);
    }
    public void deleteObserver ( Observer observer ){
        observers.remove(observer);
    }
    public void setStatus(String status) {
        this.status = status; //like "Ready"

        for (Observer observer : observers){
            observer.update(status);
        }

    }



}



