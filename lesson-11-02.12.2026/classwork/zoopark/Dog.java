public class Dog extends Animal {
    public Dog(String name, int age) {
        super(name, age);
    }

    public Dog(String name) {
        super(name, 0);
    }

    public String fetch() {
        return String.format("%s несет мячик!", super.getName());
    }

    @Override
    public String makeSound() {
        return "Wwwoooww";
    }

    @Override
    public String toString() {
        return String.format("Dog(name=%s, age=%d)", super.getName(), super.getAge());
    }
}