import observer.SmartHomeController;
import observer.devices.AirConditioner;
import observer.devices.LightSystem;
import observer.devices.SecuritySystem;

public class Main {
    public static void main(String[] args) {
        SmartHomeController controller = new SmartHomeController();

        LightSystem light = new LightSystem();
        AirConditioner ac = new AirConditioner();
        SecuritySystem security = new SecuritySystem();

        controller.attach(light);
        controller.attach(ac);
        controller.attach(security);

        controller.setEvent("night");
        controller.setEvent("hot");
        controller.setEvent("away");
        controller.setEvent("day");
        controller.setEvent("home");
    }
}
