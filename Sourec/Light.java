package smartHomeSystem;

public class Light implements SmartDevice {
    // Attributes (fields) to store device information
    private String name;
    private int brightness; // Range from 0 to 100
    private boolean isOn;

    // Constructor to initialize all fields when creating a new Light object
    public Light(String name, int brightness) {
        this.name = name;
        this.brightness = brightness;
        this.isOn = false; // By default, the light is off when created
    }

    // Implementing the turnOn method from SmartDevice interface
    @Override
    public void turnOn() {
        this.isOn = true;
    }

    // Implementing the turnOff method from SmartDevice interface
    @Override
    public void turnOff() {
        this.isOn = false;
    }

    // Implementing the displayDeviceInfo method from SmartDevice interface
    @Override
    public void displayDeviceInfo() {
        System.out.println("Device Name: " + name);
        System.out.println("Type: Light");
        System.out.println("Brightness Level: " + brightness);
        System.out.println("Status: " + (isOn ? "ON" : "OFF"));
    }
}
