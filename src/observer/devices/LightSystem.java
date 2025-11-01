package observer.devices;

import observer.Observer;

public class LightSystem implements Observer {
    @Override
    public void update(String event) {
        if (event.equalsIgnoreCase("night")) {
            System.out.println("LightSystem: ON.");
        } else if (event.equalsIgnoreCase("day")) {
            System.out.println("LightSystem: OFF.");
        }
    }
}
