public class Main {
    public static void print(String message) {
        System.out.println(message);
    }
    
    public static void main(String[] args) {
        Animal[] zoopark = {
            new Cat("Собака", 6),
            new Dog("Кошка", 7),
            new Bird("Пискун", 6, false),
            new Bird("Каркун", 7, true)
        };

        for (Animal zver : zoopark) {
            print(zver.makeSound());

            if (zver instanceof Bird) {
                print(((Bird) zver).fly());
            }
        }
    }
}