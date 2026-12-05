public class Main {
    public static void print(String message) {
        System.out.println(message);
    }

    public static void main(String[] args) {
        Vehicle[] transports = {
            new Car("BMW", 250, true, "Бензин"),
            new Car("Tesla", 260, false, "Электричество"),
            new Bicycle("Stels", 45, true, 21),
            new Bicycle("Forward", 40, false, 7),
            new Motorcycle("Yamaha", 280, true, 600)
        };

        for (Vehicle transport : transports) {
            print(transport.move());

            if (transport instanceof Car) {
                print(((Car) transport).refuel());
            }

            if (transport instanceof Bicycle) {
                print(((Bicycle) transport).changeGear(2));
            }

            if (transport instanceof Motorcycle) {
                print(((Motorcycle) transport).startEngine());
            }
        }

        print("");
        print("Проверка ошибки передачи:");
        Bicycle forward = (Bicycle) transports[3];
        print(forward.changeGear(99));
        print(forward.changeGear());

        Vehicle fastest = transports[0];
        for (Vehicle transport : transports) {
            if (transport.getMaxSpeed() > fastest.getMaxSpeed()) {
                fastest = transport;
            }
        }

        print("");
        print("Самый быстрый транспорт:");
        print(fastest.displayInfo());
    }
}
