public class Bird extends Animal {
    private final boolean canFly;
    
    public Bird(String name, int age, boolean canFly) {
        super(name, age);
        this.canFly = canFly;
    }

    public boolean getCanFly() {
        return canFly;
    }
    
    public String fly() {
        return getCanFly()?"Птица летит":"Птица падает";
    }   

    @Override
    public String makeSound() {
        return "Pi pi 3,14 кар кар машина";
    }

    @Override
    public String toString() {
        return String.format("Bird(name=%s, age=%d)", super.getName(), super.getAge());
    }
}