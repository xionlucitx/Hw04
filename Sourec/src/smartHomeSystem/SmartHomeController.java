package smartHomeSystem;

import java.util.Scanner;

public class SmartHomeController {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DeviceManager deviceManager = new DeviceManager();

        System.out.print("How many devices do you want to add? ");
        int numDevices = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < numDevices; i++) {
            System.out.println("Enter the type of device you want to add (Light or Thermostat):");
            String deviceType = scanner.nextLine().trim();

            switch (deviceType) {
                case "Light":
                    System.out.print("Enter the name of the light: ");
                    String lightName = scanner.nextLine();
                    System.out.print("Enter the brightness level (0-100): ");
                    int brightness = Integer.parseInt(scanner.nextLine());
                    SmartDevice light = new Light(lightName, brightness);
                    deviceManager.addDevice(light);
                    System.out.println("Light " + lightName + " got added successfully!");
                    break;
                case "Thermostat":
                    System.out.print("Enter the name of the thermostat: ");
                    String thermostatName = scanner.nextLine();
                    System.out.print("Enter the temperature in Fahrenheit: ");
                    double temperature = Double.parseDouble(scanner.nextLine());
                    SmartDevice thermostat = new Thermostat(thermostatName, temperature);
                    deviceManager.addDevice(thermostat);
                    System.out.println("Thermostat " + thermostatName + " got added successfully!");
                    break;
                default:
                    System.out.println("Invalid device type.");
                    i--; // Decrement the loop counter to repeat this iteration if needed
            }
        }

        // Display all devices after adding them
        deviceManager.displayAllDevices();
    }
}
