public abstract class SmartDevice {
    private final String name;
    private static int totalDevices = 0;

    public SmartDevice(String name) {
        this.name = name;
        totalDevices++;
    }

    public String getName() {
        return name;
    }

    public abstract int getPowerConsumption();

    public static int getTotalDevices() {
        return totalDevices;
    }
}