package observer;

import java.util.ArrayList;
import java.util.List;

public class SmartHomeController implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private String event;

    @Override
    public void attach(Observer o) {
        observers.add(o);
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(event);
        }
    }

    public void setEvent(String event) {
        this.event = event;
        System.out.println("\n[Controller] New event: " + event);
        notifyObservers();
    }
}
