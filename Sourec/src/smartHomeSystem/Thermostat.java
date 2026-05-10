package smartHomeSystem;

public class Thermostat implements SmartDevice {
    // Attributes (fields) to store device information
    private String name;
    private double temperature; // Temperature in Fahrenheit
    private boolean isOn;

    // Constructor to initialize all fields when creating a new Thermostat object
    public Thermostat(String name, double temperature) {
        this.name = name;
        this.temperature = temperature;
        this.isOn = false; // By default, the thermostat is off when created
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
        System.out.println("Type: Thermostat");
        System.out.println("Temperature: " + temperature + "°F");
        System.out.println("Status: " + (isOn ? "ON" : "OFF"));
    }
}
