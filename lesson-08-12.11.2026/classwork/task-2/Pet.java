public class Pet {
    private final String name;
    private int energy;
    private int mood;

    public Pet(String name, int energy, int mood) {
        this.name = name;
        setEnergy(energy);
        setMood(mood);
    }

    public Pet(String name, int energy) {
        this(name, energy, 50);
    }

    public Pet(String name) {
        this(name, 100);
    }

    public String getName() {
        return name;
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int newEnergy) {
        energy = newEnergy>100?100:(newEnergy<0?0:newEnergy);
    }
    
    public void setMood(int newMood) {
        mood = newMood>100?100:(newMood<0?0:newMood);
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
        setMood(mood+5);

        return String.format(
            "Вы поиграли с %s!%n%nEnergy -> %s%nMood -> %s",
            name,
            gFV(energy),
            gFV(mood)
        );
    }

    public String rest() {
        setEnergy(energy+20);

        return String.format(
            "%s отдохнул!%n%nEnergy -> %s", 
            name, gFV(energy)
        );
    }

    public String giveTreat() {
        setMood(mood+10);
        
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