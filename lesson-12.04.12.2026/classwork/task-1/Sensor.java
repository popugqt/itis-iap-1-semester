public final class Sensor extends SmartDevice {
    private int temperature;
    private final int power = 5;

    public Sensor(String name, int temperature) {
        super(name);
        setTemperature(temperature);
    }

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    public boolean isAboveLimit(int limit) {
        return getTemperature() > limit;
    }
    
    @Override
    public int getPowerConsumption() {
        return power;
    }
}