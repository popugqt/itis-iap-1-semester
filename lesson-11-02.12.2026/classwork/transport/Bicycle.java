public class Bicycle extends Vehicle {
    private final int gearCount;

    public Bicycle(String brand, int maxSpeed, boolean isDriving, int gearCount) {
        super(brand, maxSpeed, isDriving);

        this.gearCount = Math.max(gearCount, 1);
    }

    public int getGearCount() {
        return gearCount;
    }

    @Override
    public String move() {
        return getIsDriving()?"Велик едет по велодорожке":"Велик стоит на велодорожке";
    }

    public String changeGear(int gear) {
        return (gear >= 1 && gear <= gearCount)?String.format("Выбрана передача %d", gear):"Ошибка: передачи " + gear + " нет, доступно от 1 до " + gearCount;
    }

    public String changeGear() {
        return changeGear(1);
    }

    @Override
    public String toString() {
        return String.format("Bicycle(brand=%s, maxSpeed=%d, gearCount=%d)", getBrand(), getMaxSpeed(), gearCount);
    }
}
