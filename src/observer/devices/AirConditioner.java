package observer.devices;

import observer.Observer;

public class AirConditioner implements Observer {
    @Override
    public void update(String event) {
        if (event.equalsIgnoreCase("hot")) {
            System.out.println("AirConditioner: ON.");
        } else if (event.equalsIgnoreCase("cold")) {
            System.out.println("AirConditioner: OFF.");
        }
    }
}
