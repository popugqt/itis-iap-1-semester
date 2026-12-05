public class Motorcycle extends Vehicle {
    private final int engineCapacity;

    public Motorcycle(String brand, int maxSpeed, boolean isDriving, int engineCapacity) {
        super(brand, maxSpeed, isDriving);

        this.engineCapacity = engineCapacity;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    @Override
    public String move() {
        return getIsDriving()?"Мотоцикл мчится по трассе":"Мотоцикл стоит на трассе";
    }

    public String startEngine() {
        return String.format("Двигатель %s запущен (%d см³), вжух вжух", getBrand(), engineCapacity);
    }

    @Override
    public String toString() {
        return String.format("Motorcycle(brand=%s, maxSpeed=%d, engineCapacity=%d)", getBrand(), getMaxSpeed(), engineCapacity);
    }
}
