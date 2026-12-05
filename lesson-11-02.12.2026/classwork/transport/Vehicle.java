public class Vehicle {
    private final String brand;
    private final int maxSpeed;
    private boolean isDriving;

    public Vehicle(String brand, int maxSpeed, boolean isDriving) {
        this.brand = brand;
        this.maxSpeed = Math.max(maxSpeed, 0);
        this.isDriving = isDriving;
    }

    public String getBrand() {
        return brand;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public boolean getIsDriving() {
        return isDriving;
    }

    public String move() {
        return isDriving?"ТрансПорт едет":"ТрансПорт не едет";
    }

    public String displayInfo() {
        return String.format("Марка: %s, макс. скорость: %d км/ч", brand, maxSpeed);
    }

    public String toString() {
        return String.format("Vehicle(brand=%s, maxSpeed=%d, isDriving=%b)", brand, maxSpeed, isDriving);
    }
}
