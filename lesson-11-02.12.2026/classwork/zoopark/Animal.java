public class Animal {
    private final String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Animal(String name) {
        this(name, 0);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    
    public String makeSound() {
        return "Я животное";
    }

    public String toString() {
        return String.format("Animal(name=%s, age=%d)", getName(), getAge());
    }
}