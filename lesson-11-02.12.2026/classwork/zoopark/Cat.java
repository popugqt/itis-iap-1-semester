public class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }

    public Cat(String name) {
        super(name, 0);
    }

    public String purr() {
        return String.format("%s издает яростный meoowww ^w^", getName());
    }

    @Override
    public String makeSound() {
        return "Meoww";
    }
    
    @Override
    public String toString() {
        return String.format("Cat(name=%s, age=%d)", super.getName(), super.getAge());
    }
}