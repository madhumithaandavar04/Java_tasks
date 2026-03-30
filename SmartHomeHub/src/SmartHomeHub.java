import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Device {
    void turnoff();
    void turnOn();
}
class SmartDoor implements Device {
    @Override
    public void turnOn() {
        System.out.println("Smart Door turned on");
    }
    public void turnoff() {
        System.out.println("Smart Door turned off");
    }
}
class SmartLight implements Device {
    @Override
    public void turnOn() {
        System.out.println("Smart Light turned on");
    }
    public void turnoff() {
        System.out.println("Smart Light turned off");
    }
}
class Alexa implements Device {
    @Override
    public void turnOn() {
        System.out.println("Alexa turned on");
    }
    public void turnoff() {
        System.out.println("Smart tv turned off");
    }
}
class DeviceFactory {
    /**
     *
     * @param device
     * @return Device
     */
    public Device createDevice(String device) {
        if (device.equalsIgnoreCase("smartlight")) {
            return new SmartLight();
        } else if (device.equalsIgnoreCase("Alexa")) {
            return new Alexa();
        } else if (device.equalsIgnoreCase("SmartDoor")) {
            return new SmartDoor();
        }
        return null;
    }
}

/**
 * -----Builder pattern--------
 */
class SecuritySystem {
    private boolean hasAlarm;
    private int numberOfCameras;
    private int numberOfSensors;

    // private constructor so only the builder only can create object
    private SecuritySystem(Builder builder) {
        this.hasAlarm = builder.hasAlarm;
        this.numberOfCameras = builder.numberOfCameras;
        this.numberOfSensors = builder.numberOfSensors;
    }
    public static class Builder {
        private boolean hasAlarm;
        private int numberOfCameras;
        private int numberOfSensors;
        /**
         * set the alarms
         * @param hasAlarm
         * @return Builder
         */
        public Builder setAlarm(boolean hasAlarm) {
            this.hasAlarm = hasAlarm;
            return this;
        }
        /**
         * set the cameras
         * @param count
         * @return Builder
         */
        public Builder setCameras(int count) {
            this.numberOfCameras = count;
            return this;
        }
        /**
         * set the sensors
         * @param count
         * @return Builder
         */
        public Builder setSensors(int count) {
            this.numberOfSensors = count;
            return this;
        }
        /**
         * building the security system
         * @return SecuritySystem
         */
        public SecuritySystem build() {
            return new SecuritySystem(this);
        }
    }
    @Override
    public String toString() {
        return "SecuritySystem [Alarm=" + hasAlarm + ",Cameras=" + numberOfCameras + ",Sensors=" + numberOfSensors
                + "]";
    }
}

/**
 * -----Singleton Pattern-------
 */
public class SmartHomeHub {
    private static SmartHomeHub SmartHomeHubIntstance;
    private static List<Device> connectedDevices;
    private SmartHomeHub() {
        connectedDevices = new ArrayList<>();
    }
    /**
     * get instance of smarthomehub
     * @return SmartHomeHub
     */
    public static SmartHomeHub getInstance() {
        if (SmartHomeHubIntstance == null) {
            return new SmartHomeHub();
        } else {
            SmartHomeHubIntstance = new SmartHomeHub();
            return SmartHomeHubIntstance;
        }
    }
    /**
     *add device
     * @param device
     */
    public void addDevice(String device) {
        DeviceFactory df = new DeviceFactory();
        Device createdDevice = df.createDevice(device);
        if (device != null) {
            connectedDevices.add(createdDevice);
            System.out.println("Device added to the hub");
        }
    }
    /**
     *  on devices when anyone enter the room
     */
    public void onPersonEnter() {
        connectedDevices.forEach(Device::turnOn);
    }
    public static void main() {
        SmartHomeHub hub = new SmartHomeHub();
        /**
         * Builder configuration
         */
        Scanner sc = new Scanner(System.in);
        boolean run = true;
        while (run) {
            System.out.println("Enter your choices:\n" + "1.Add device\n2.Person Entry\n3.Create security system\n4.Exit");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Enter the device name:[SmartLight,SmartDoor,Alexa]");
                    String device = sc.nextLine();
                    hub.addDevice(device);
                    break;
                case 2:
                    System.out.println("Person entered the house");
                    hub.onPersonEnter();
                    break;
                case 3:
                    System.out.println("Are you want alarm (true/false)");
                    boolean alarm = sc.nextBoolean();
                    System.out.println("Enter camera counts:");
                    int camera = sc.nextInt();
                    System.out.println("Enter no of sensors:");
                    int sensors = sc.nextInt();
                    SecuritySystem mSystem = new SecuritySystem.Builder().setAlarm(alarm).setCameras(camera).setSensors(sensors).build();
                    System.out.println(mSystem);
                    break;
                case 4:
                    System.out.println("------------Thank you------------");
                    run = false;
                    break;
            }

        }


    }
}