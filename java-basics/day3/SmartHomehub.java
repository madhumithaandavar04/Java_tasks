import java.util.ArrayList;
import java.util.List;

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

class SmartTV implements Device {
    @Override
    public void turnOn() {
        System.out.println("Smart TV turned on");

    }

    public void turnoff() {
        System.out.println("Smart tv turned off");

    }
}

class DeviceFactory {
    /**
     * 
     * @param device
     * @return
     */
    public Device createDevice(String device) {
        if (device.equalsIgnoreCase("light")) {
            return new SmartLight();
        } else if (device.equalsIgnoreCase("SmartTv")) {
            return new SmartTV();
        } else if (device.equalsIgnoreCase("SmartDoor")) {
            return new SmartDoor();
        }
        return null;

    }
}

/** -----Builder pattern-------- */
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
         * 
         * @param hasAlarm
         * @return
         */
        public Builder setAlarm(boolean hasAlarm) {
            this.hasAlarm = hasAlarm;
            return this;
        }

        /**
         * set the cameras
         * 
         * @param count
         * @return
         */
        public Builder setCameras(int count) {
            this.numberOfCameras = count;
            return this;
        }

        /**
         * set the sensors
         * 
         * @param count
         * @return
         */
        public Builder setSensors(int count) {
            this.numberOfSensors = count;
            return this;
        }

        /**
         * building the security system
         * 
         * @return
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

/** -----Singleton Pattern------- */
public class SmartHomehub {
    private static SmartHomehub SmartHomehubIntstance;
    private List<Device> connectedDevices;

    private SmartHomehub() {

        connectedDevices = new ArrayList<>();

    }

    public static SmartHomehub getInstance() {
        if (SmartHomehubIntstance == null) {
            return new SmartHomehub();
        } else {
            SmartHomehubIntstance = new SmartHomehub();
            return SmartHomehubIntstance;
        }
    }

    public void addDevice(String device) {
        DeviceFactory df = new DeviceFactory();
        Device createdDevice = df.createDevice(device);
        if (device != null) {
            connectedDevices.add(createdDevice);
            System.out.println("Device added to the hub");
        }
    }

    public static void main() {

        /**
         * Singleton
         */
        SmartHomehub hub = new SmartHomehub();

        /**
         * Factory creation
         */

        hub.addDevice("SmartTv");

        /**
         * Builder configuration
         */

        SecuritySystem mSystem = new SecuritySystem.Builder().setAlarm(true).setCameras(4).setSensors(3).build();
        System.out.print(mSystem);

    }
}