public class Car extends Vehicle {
    private final String fuelType;

    public Car(String brand, int maxSpeed, boolean isDriving, String fuelType) {
        super(brand, maxSpeed, isDriving);

        this.fuelType = fuelType;
    }

    public String getFuelType() {
        return fuelType;
    }

    @Override
    public String move() {
        return getIsDriving()?"Машина едет по дороге":"Машина стоит на дороге";
    }

    public String refuel() {
        return String.format("Заправка: %s", fuelType);
    }

    @Override
    public String displayInfo() {
        return String.format("%s, топливо: %s", super.displayInfo(), fuelType);
    }

    @Override
    public String toString() {
        return String.format("Car(brand=%s, maxSpeed=%d, fuelType=%s)", getBrand(), getMaxSpeed(), fuelType);
    }
}
