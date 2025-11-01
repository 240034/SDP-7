package observer.devices;

import observer.Observer;

public class SecuritySystem implements Observer {
    @Override
    public void update(String event) {
        if (event.equalsIgnoreCase("away")) {
            System.out.println("SecuritySystem: ON.");
        } else if (event.equalsIgnoreCase("home")) {
            System.out.println("SecuritySystem: OFF.");
        }
    }
}
