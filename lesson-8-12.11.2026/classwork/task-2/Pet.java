public class Pet {
    private String name;
    private int energy;
    private int mood;

    public Pet(String name, int energy, int mood) {
        this.name = name;
        this.energy = energy;
        this.mood = mood;

        if (energy < 0 || energy > 100) {
            throw new Error("Энергия должна быть от 0 до 100");
        }
        
        if (mood < 0 || mood > 100) {
            throw new Error("Настроение должно быть от 0 до 100");
        }
    }

    public Pet(String name, int energy) {
        this(name, energy, 50);
    }

    public Pet(String name) {
        this(name, 100);
    }

    private Pet() {}

    public String getName() {
        return name;
    }

    public int getEnergy() {
        return energy;
    }

    public int getMood() {
        return mood;
    }

    public String getStatus() {
        return String.format(
            "%s %s %s%n"+
            "Energy: %s%n"+
            "Mood: %s%n%s",
            "*".repeat(10),
            name,
            "*".repeat(10),
            gFV(energy), 
            gFV(mood),
            "*".repeat(22+name.length())
        );
    }

    public String play() {
        if (energy < 10) {
            return name + " слишком устал(-а), чтобы поиграть с тобой :((";
        }

        energy -= 10;
        mood += 5;

        if (mood > 100) {
            mood = 100;
        }

        return String.format(
            "Вы поиграли с %s!%n%nEnergy -> %s%nMood -> %s",
            name,
            gFV(energy),
            gFV(mood)
        );
    }

    public String rest() {
        energy += 20;

        if (energy > 100) {
            energy = 100;
        }

        return String.format(
            "%s отдохнул!%n%nEnergy -> %s", 
            name, gFV(energy)
        );
    }

    public String giveTreat() {
        mood += 10;

        if (mood > 100) {
            mood = 100;
        }
        
        return String.format(
            "%s скушал вкусняшку!%n%nMood -> %s", 
            name, gFV(mood)
        );
    }

    private String getFormattedValue(int value, int valueLimit) {
        return String.format("%d/%d", value, valueLimit);
    }

    private String gFV(int value) {
        return getFormattedValue(value, 100);
    }
}