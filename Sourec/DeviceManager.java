package smartHomeSystem;

import java.util.ArrayList;

public class DeviceManager {
    // An ArrayList to store all devices
    private ArrayList<SmartDevice> deviceList = new ArrayList<>();

    // Method to add a new device to the list
    public void addDevice(SmartDevice device) {
        deviceList.add(device);
    }

    // Method to display information about all devices
    public void displayAllDevices() {
        System.out.println("DEVICE SUMMARY");
        
        if (deviceList.isEmpty()) {
            System.out.println("No devices to display.");
        } else {
            for (SmartDevice device : deviceList) {
                device.displayDeviceInfo();
                System.out.println("-------------------"); // Separator between devices
            }
        }
    }
}
