public class SmartLight extends SmartDevice implements Switchable {
    private int brightness;
    private boolean state = false;
    private final int MAX_BRIGHTNESS = 100;
    private final int MAX_POWER = 60;

    public SmartLight(String name, int brightness) {
        super(name);
        setBrightness(brightness);
    }

    public SmartLight(String name) {
        super(name);
        setBrightness();
    }

    public int getBrightness() {
        return brightness;
    }

    public boolean getState() {
        return state;
    }

    public void setBrightness(int brightness) {
        this.brightness = Math.min(Math.max(brightness, 0), MAX_BRIGHTNESS);
    }

    public void setBrightness() {
        brightness = 50;
    }

    @Override
    public void turnOn() {
        state = true;
    }

    @Override
    public void turnOff() {
        state = false;
    }

    @Override
    public int getPowerConsumption() {
        if (!getState()) {
            return 0;
        }

        return MAX_POWER * brightness / MAX_BRIGHTNESS;
    }
}